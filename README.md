# PAJC 2027 - Laboratorio

Materiale del laboratorio del corso di Programmazione Avanzata Java e C (PAJC), Università degli Studi di Brescia.

Ogni cartella Java è un progetto Eclipse importabile direttamente nel workspace (File > Import > Existing Projects into Workspace). Le cartelle della parte C (`LC-…`, `BC-…`) sono sorgenti con un `Makefile`: si aprono con Visual Studio Code o da terminale (`make`; C17 con gcc o clang). Per VS Code la configurazione è già nel repository (`.vscode/`): la guida per macOS, Linux e Windows è [VSCODE.md](VSCODE.md) e `./setup-vscode.sh` controlla e installa i prerequisiti. In `risorse/` c'è il materiale da copiare per un esercizio nuovo (il `Makefile` modello con un `main.c`, il modello di programma a più file).

<!-- progetti: tabella scritta da scripts/lab (pajc-new-world), non modificarla a mano -->
| Progetto | Contenuto |
|----------|-----------|
| `Hello` | Hello world! |
| `CalcCLI` | Calcolatrice a riga di comando, dalla versione base all'uso delle lambda expression |
| `LezLambda` | Primi passi con le classi anonime e lambda expression |
| `LabAnsiColor` | Le sequenza di escape ansi per gestire i colori della console, con un po' di lambda per gestire comandi |
| `LabLambda` | Lambda di base, un cronometro per task generici |
| `FileUtil` | Utility per la gestione di file |
| `LezStream` | Esempi svolti a lezione, dall'approccio tradizionale agli stream e generatori |
| `LezGUI_01` | Una primissa GUI con una JLabel ed un JButton (e chiaramente una JForm...) |
| `LabStream` | Stream, esempi base |
| `LabGUI01` | Primi passi nella GUI Java Swing |
| `LezThread01` | Esempi sui thread, dall'uso della classe Thread ai primi passi con gli ExecutorService |
| `LezThread02` | Executor Service & Future |
| `LezThread03-Concorrenza` | Concorrenza tra thread, blocchi synchronized |
| `LabGUI02` | Aggiungiamo qualche componente grafico |
| `LabGUI03` | Usiamo JSlider per definire un colore RGB |
| `LabGUI04` | Una JList personalizzata per visualizzare i font di sistema |
| `LabThreadPrimi` | Il numero di numeri primi in un intervallo, multithread |
| `LabGUI05` | Creiamo un componente custom tastierino numerico |
| `LabGraphics01` | Primi passi con le primitive grafiche |
| `LezPrimeGUI` | Primi esempi di GUI e Thread |
| `LabGraphics02` | La scacchiera |
| `LabGraphicsMouse` | Interagire con il mouse, la cometa |
| `LabGraphics03` | Scacchiera: coordinate mondo e coordinate schermo |
| `LabTA01` | Trasformazione dei sistemi di riferimento |
| `LabPalline` | Prima versione di un mondo di palline che rimbalzano |
| `LabPalline-01` | Le palline rimbalzano come in LabPalline, ma con lo stato nella Pallina (campi privati mutabili) e Vec2 come valore immutabile verso l'esterno |
| `LezNetowrk01` | Primo modello Client/Server via Socket |
| `LabWhatsApp-01` | Nucleo base da cui partire per creare la vostra versione di WhatsApp. |
| `LabWhatsApp-02` | Evoluzione di `LabWhatsApp-01` funzionamneto con protocollo a comandi |
| `LabMandelbrot` | Mandelbrot single-thread |
| `LabMandelbrot-Eventi` | Evoluzione di LabMandelbrot con gestione degli aggiornamenti del model tramite eventi |
| `LabMandelbrot-MT` | Evoluzione di LabMandelbrot-Eventi con supporto multithread nella creazione dell'insieme |
| `c-lez-misc` |  |
| `clab-calc` | Un esempio similie alla calcolatrice CLI Java ma con puntatori a funzioni C ed una gestione multifile del progetto |
| `LabMandelbrot-XTRA` | Evoluzione di `LabMandelbrot-MT` |
| `LabAsteroids-01` | Asteroid - single player - versione base |
| `LabAsteroids-02` | Asteroid: ora l'astronave ha motore ed armi funzionanti! |
| `LabAsteroids-03` | Arrivano gli asteroidi e le collisioni! |
| `LezReflection` |  |
| `LabAsteroids-03A` | Prepariamoci per andare in rete, serializziamo i dati e gestiamo un universo con più utenti |
| `LabAsteroids-04` | ...ed ora anche in rete! |
<!-- /progetti -->
