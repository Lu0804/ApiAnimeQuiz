# Progetto anime quiz con uso API e locale

### Servizio API:

<span style="color:#2ea121">GET</span>:  <span style="color:#3370ff">https://api.jikan.moe/v4/seasons/upcoming</span>



### Funzionamento progetto:

Il progetto è un gioco a quiz in stile **"Higher or Lower"** (Più alto o Più basso) a tema **Anime**. L'obiettivo del giocatore è indovinare se un determinato valore numerico di un anime (come il punteggio, il numero di episodi o l'anno di uscita) è maggiore o minore rispetto a quello di un altro anime.

*All'inizio della partita* l'utente sceglierà che valore numerico dovrà comnfrontare pqer questa partita



### Regole

La partita inizia con Il sistema che azzera il punteggio, imposta le vite a disposizione ed estrae casualmente due anime distinti dal catalogo.  Al giocatore viene mostrato il valore di riferimento del primo anime (`sfidanteA`) e deve indovinare se il valore del secondo anime (`sfidanteB`) sia più alto (`HIGHER`) o più basso (`LOWER`).

##### Possibili riultati:

- **Se indovina:** Il punteggio aumenta.

- **Se sbaglia:** Perde una vita.

I turni continuano, Il secondo anime (`sfidanteB`) diventa il nuovo punto di riferimento (`sfidanteA`), e viene estratto un nuovo sfidante casuale dalla lista di elementi ancora disponibili (*evitando ripetizioni* nella stessa partita).

### Conclusione partita

Il gioco termina quando il giocatore esaurisce tutte le vite (`vite <= 0`) oppure raggiunge il limite massimo di round previsti dalla partita (15 turni).
