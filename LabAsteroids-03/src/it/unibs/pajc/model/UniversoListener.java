package it.unibs.pajc.model;

/**
 * Chi vuole sapere che cosa succede nell'universo. Il fotogramma dice com'è l'universo adesso;
 * i fatti (un urto, uno sparo) durano un istante e in un fotogramma non si vedono: per questi
 * c'è il listener. I metodi sono default: ciascuno ascolta solo ciò che gli interessa.
 */
public interface UniversoListener {

	/** La navicella è stata distrutta. */
	record NavicellaColpita(Vec2 posizione, Vec2 velocita) { }

	/** È partito un colpo. */
	record Sparo(Vec2 posizione) { }

	/** Un asteroide è stato colpito, da un proiettile o dalla navicella. */
	record AsteroideColpito(Vec2 posizione, Vec2 velocita, Asteroide.Taglia taglia) { }

	default void navicellaColpita(NavicellaColpita evento) { }
	default void sparo(Sparo evento) { }
	default void asteroideColpito(AsteroideColpito evento) { }
}
