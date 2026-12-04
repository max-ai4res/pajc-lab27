package it.unibs.pajc.model;

import java.util.*;
import java.util.function.Consumer;

import it.unibs.pajc.model.UniversoListener.*;

public class Universo {
	private final double larghezza, altezza;
	private final Spaceship navicella;
	private int prossimoId = 1;

	public Universo(double larghezza, double altezza) {
		this.larghezza = larghezza;
		this.altezza = altezza;
		this.navicella = new Spaceship(prossimoId++, new Vec2(larghezza / 2, altezza / 2));
		rnd = new Random();

		for(int i=0; i<ASTEROIDI_INIZIALI; i++)
			this.asteroidi.add(nuovoAsteroide());
	}

	public double larghezza() { return larghezza; }
	public double altezza() { return altezza; }
	public Spaceship navicella() { return navicella; }

	public Fotogramma fotogramma() {
		List<Sagoma> sagome = new ArrayList<>();
		if(navicella.presente())
			sagome.add(navicella.sagoma());

		for(Proiettile p: proiettili)
			sagome.add(p.sagoma());

		for(Asteroide a: asteroidi)
			sagome.add(a.sagoma());

		return new Fotogramma(tempo, larghezza, altezza, sagome);
	}

	public void applicaComandi(Comandi comandi) {
		navicella.applicaComandi(comandi);

	}

	public static final double PASSO = 1.0 /  120;
	public static final double DT_MAX = 0.1;
	private double tempo;
	private double accumulatore;

	public double tempo() { return tempo; }

	public void stepNext(double dt) {
		accumulatore += Math.min(dt, DT_MAX);
		while(accumulatore > PASSO - 1e-12) {
			stepNext();
			accumulatore -= PASSO;
		}

		annuncia();		// a passi conclusi, con lo stato già a posto
	}

	private void stepNext() {
		navicella.stepNext(PASSO, larghezza, altezza);

		for(Asteroide a: asteroidi)
			a.stepNext(PASSO, larghezza, altezza);

		for(Proiettile p: proiettili)
			p.stepNext(PASSO, larghezza, altezza);
		tempo += PASSO;

		spara();
		colpisci();
		urta();

		// a fine passo: nessuna lista cambia mentre la si scorre
		proiettili.removeIf(p -> !p.viva());
		asteroidi.removeIf(a -> !a.viva());

		if(asteroidi.isEmpty())		// campo ripulito: ne arrivano altri
			for(int i=0; i<ASTEROIDI_INIZIALI; i++)
				asteroidi.add(nuovoAsteroide());
	}


	private void spara() {
		if(!navicella.prontaAlFuoco() || proiettili.size() >= PROIETTILI_MASSIMI)
			return;

		Vec2 v = navicella.velocita().piu(Vec2.polare(Proiettile.VELOCITA, navicella.angolo()));
		Proiettile p = new Proiettile(prossimoId++, navicella.punta(), v, navicella.angolo());
		proiettili.add(p);
		navicella.haSparato();

		Sparo evento = new Sparo(p.posizione());
		fatti.add(l -> l.sparo(evento));
	}

	// PROIETTILI
	public static final int PROIETTILI_MASSIMI = 6;
	private final List<Proiettile> proiettili = new ArrayList<Proiettile>();


	// ASTEROIDI
	public static final int ASTEROIDI_INIZIALI = 10;
	public static final double DISTANZA_DI_RISPETTO = 8;
	private final Random rnd;
	private final List<Asteroide> asteroidi = new ArrayList<Asteroide>();

	/** Un asteroide grande, in un punto a caso ma lontano dalla navicella. */
	private Asteroide nuovoAsteroide() {
		Vec2 pos;
		do {
			pos = new Vec2(rnd.nextDouble() * larghezza, rnd.nextDouble() * altezza);
		} while(distanza(pos, navicella.posizione()) < DISTANZA_DI_RISPETTO);

		Vec2 vel = Vec2.polare(1 + 2 * rnd.nextDouble(), rnd.nextDouble() * Math.PI * 2);
		return new Asteroide(prossimoId++, pos, vel, Asteroide.Taglia.GRANDE, rnd);
	}

	/** I due pezzi di un asteroide colpito: si allontanano in versi opposti. Nessuno, se era piccolo. */
	private List<Asteroide> pezzi(Asteroide a) {
		Asteroide.Taglia taglia = a.taglia().piuPiccola();
		if(taglia == null)
			return List.of();

		double direzione = rnd.nextDouble() * 2 * Math.PI;
		Vec2 spinta = Vec2.polare(1.2 + 1.8 * rnd.nextDouble(), direzione);
		Vec2 scarto = Vec2.polare(taglia.raggio * 0.6, direzione);
		return List.of(
				new Asteroide(prossimoId++, a.posizione().piu(scarto), a.velocita().piu(spinta), taglia, rnd),
				new Asteroide(prossimoId++, a.posizione().meno(scarto), a.velocita().meno(spinta), taglia, rnd));
	}

	/** Spegne l'asteroide, lo annuncia e restituisce i pezzi che ne restano. */
	private List<Asteroide> spezza(Asteroide a) {
		a.spegni();
		AsteroideColpito evento = new AsteroideColpito(a.posizione(), a.velocita(), a.taglia());
		fatti.add(l -> l.asteroideColpito(evento));
		return pezzi(a);
	}


	// UNIVERSO TOROIDALE
	/** Lo spostamento più corto da a verso b: passa dal bordo, se conviene. */
	private Vec2 daVerso(Vec2 a, Vec2 b) {
		return new Vec2(
				Geometria.piuCorta(b.x() - a.x(), larghezza),
				Geometria.piuCorta(b.y() - a.y(), altezza));
	}

	private double distanza(Vec2 a, Vec2 b) { return daVerso(a, b).modulo(); }


	// COLLISIONI
	/** I colpi della navicella contro gli asteroidi che incontrano. */
	private void colpisci() {
		List<Asteroide> pezzi = new ArrayList<>();
		for(Proiettile p: proiettili)
			for(Asteroide a: asteroidi)
				if(p.viva() && a.viva() && colpisce(p, a)) {
					p.spegni();
					pezzi.addAll(spezza(a));
				}

		asteroidi.addAll(pezzi);	// dopo i cicli: non si aggiunge a una lista mentre la si scorre
	}

	/**
	 * Il proiettile ha colpito il bersaglio in questo passo. Un proiettile è piccolo e veloce:
	 * guardando solo dov'è adesso potrebbe aver già attraversato uno spigolo. Si prova allora
	 * il tratto percorso nel passo, visto dal bersaglio.
	 */
	private boolean colpisce(Proiettile p, Entita a) {
		Vec2 adesso = a.posizione().piu(daVerso(a.posizione(), p.posizione()));
		Vec2 prima = adesso.meno(p.velocita().meno(a.velocita()).per(PASSO));
		double tratto = adesso.meno(prima).modulo();
		if(adesso.meno(a.posizione()).modulo() > a.raggio() + tratto)
			return false;	// prima i cerchi: costano poco

		return Geometria.tocca(a.contorno(a.posizione()), prima, adesso);
	}

	/** Asteroide contro navicella: si rompono tutti e due. */
	private void urta() {
		List<Asteroide> pezzi = new ArrayList<>();
		for(Asteroide a: asteroidi)
			if(a.viva() && navicella.vulnerabile() && siToccano(navicella, a)) {
				distruggiNavicella();
				pezzi.addAll(spezza(a));
			}

		asteroidi.addAll(pezzi);
	}

	/**
	 * Due entità si toccano: prima i cerchi, che scartano quasi tutte le coppie; solo dopo i
	 * contorni veri. La seconda è messa accanto alla prima per la via più corta, così l'urto
	 * a cavallo del bordo è un urto come gli altri.
	 */
	private boolean siToccano(Entita a, Entita b) {
		Vec2 versoB = daVerso(a.posizione(), b.posizione());
		if(versoB.modulo() > a.raggio() + b.raggio())
			return false;

		return Geometria.siToccano(a.contorno(a.posizione()), b.contorno(a.posizione().piu(versoB)));
	}

	/** La navicella è distrutta: lo si annuncia, e rinasce dov'era (per un po' invulnerabile). */
	private void distruggiNavicella() {
		NavicellaColpita evento = new NavicellaColpita(navicella.posizione(), navicella.velocita());
		fatti.add(l -> l.navicellaColpita(evento));
		navicella.distruggi(navicella.posizione(), true);
	}


	// LISTENER
	private final List<UniversoListener> listeners = new ArrayList<>();
	private final List<Consumer<UniversoListener>> fatti = new ArrayList<>();	// da annunciare

	public void addUniversoListener(UniversoListener l) { listeners.add(l); }
	public void removeUniversoListener(UniversoListener l) { listeners.remove(l); }

	/** I fatti accaduti nei passi appena fatti, a chi ascolta in questo momento. */
	private void annuncia() {
		List<Consumer<UniversoListener>> daDire = List.copyOf(fatti);
		fatti.clear();
		for(Consumer<UniversoListener> fatto: daDire)
			for(UniversoListener l: List.copyOf(listeners))
				fatto.accept(l);
	}

}
