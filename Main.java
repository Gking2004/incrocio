class Main {
  public static void main(String[] args) {
    System.out.println( "\033[0;34m" );
    System.out.println(Colori.NOCURSOR+"SEMAFORO\n");
   System.out.println( "\033[2J");
String domanda="SE SI VUOLE VISUALIZZARE UN SOLO SEMAFORO PREMERE 1\nPER VISUALIZZARE L'INCROCIO PREMERE 2\n";
String errato="Hai sbagliato,inserire 1 per vedere il semaforo\n2 per vedere l'incrocio: \n";
//Chiedo all'utente di inserire o 1 per vedere un sigolo semaforo,oppure due per vedere l'incrocio con 4 semafori
int risp=MieFunzioni.leggiIntero(domanda);
do{
if(risp==1){
Semaforo semaforo=new Semaforo(10,4,10);
    semaforo.attivaSemaforo();
 }else{
if(risp==2){
Incrocio inc=new Incrocio(10, 4, 10);
  inc.attivaIncrocio();
}else{
risp=MieFunzioni.leggiIntero(errato);
}
 }
  }while(risp==1 || risp==2);
}
}