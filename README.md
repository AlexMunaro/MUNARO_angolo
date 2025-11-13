Implementare un programma in Java per calcolare l'angolo fra due vettori U[] e V[] di interi di qualsivoglia dimensione.
Ricordiamo che l'angolo fra due vettori è dato dalla formula :

cos(alfa)=(U*V)/(|U|*|V|)                                   (1) 

con 
U*V = prodotto scalare = U[1]*V[1]+

U[2]*V[2]+

U[3]*V[3]+

U[4]*V[4]+....
|U| = modulo di U = sqrt(U[1]^2+

U[2]^2+

U[3]^2+

U[4]^2+....)
Quello che però viene richiesto è affidare questi 3 calcoli a 3 thread asincroni indipendenti (implements della Callable<T>) il primo calcola il prodotto scalare, il secondo il modulo di U, il terzo il modulo di V

Il main() deve controllare che ciascuno abbia finito il suo lavoro prima di procedere ed applicare la formula (1) 

Ricordiamo inoltre che per mandare in esecuzione dei thread asincroni è necessario utilizzare un opportuno esecutore della classe "ExecutorService".
