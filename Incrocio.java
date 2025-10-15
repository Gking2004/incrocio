class Incrocio extends Lampadina{
private int stato;
private Semaforo s1;
private Semaforo s2;
private Semaforo s3;
private Semaforo s4;
/*COSTRUTTORE DELL'INCROCIO
@param rosso1=tempo di durata della luce rossa
@param giallo1=tempo  di durata della luce gialla
@param verde1=tempo  di durata della luce verde
*/
public Incrocio(int rosso1,int giallo1,int verde1){
//Vado ad assegnare ai due oggetti semaforo i tempi delle luci
s1= new Semaforo(rosso1,giallo1,verde1);
s2= new Semaforo(rosso1,giallo1,verde1);
s3= new Semaforo(rosso1,giallo1,verde1);
s4= new Semaforo(rosso1,giallo1,verde1);
}
/*FUNZIONE PER ATTIVARE L'INCROCIO
@param cont=mi serve per ripartire drosso rosso,se il parametro varrà 0 significa che ha finito il primo ed il terzo semaforo e che dovrà partire il secondo ed il quartosemaforo dal verde,in  caso il parametro valesse 1 dovrà ripartire il primo semaforo ed il secondo.*/
public void attivaIncrocio(){
  long tempo;//Tempo corrente
 int cont=0;
    while(true){
      tempo=System.currentTimeMillis(); 
       switch(this.stato){
          //SITUAZIONE INIZIALE in cui tutti i semafori sono rossi
         case 0:
           s1.accendiLuceRossa();
           s2.accendiLuceRossa();
           s3.accendiLuceRossa();
           s4.accendiLuceRossa();
            System.out.println(this);
   while(System.currentTimeMillis()<(tempo+(2*1000)));
          if(cont==0){
          stato=3;
          }else{
          stato=1;
          }
            break;
          //SITUAZIONE 1 dove dobvrà essere verde il primo ed il terzo semaforo
          case 1:
          s1.accendiLuceVerde();
          s2.accendiLuceRossa();
          s3.accendiLuceVerde();
          s4.accendiLuceRossa();
           System.out.println(this); 
     while(System.currentTimeMillis()<(tempo+s1.getTV()));
          stato=2;
           break;
           //SITUAZIONE 2 qui il primo ed il terzo semaforo dovranno essere verdi,imposto il valore di cont=0 per far ritornare tutto al primo caso e da li andare al 3 caso
         case 2:
           s1.accendiLuceGialla();
          s2.accendiLuceRossa();
           s3.accendiLuceGialla();
          s4.accendiLuceRossa();
            System.out.println(this);
   while(System.currentTimeMillis()<(tempo+s1.getTG()));
          stato=0;
          cont=0;
            break;
            //SITUAZIONE 3 qui inizia il secondo ed il quarto semaforo che saranno di colre verde
         case 3:
           s1.accendiLuceRossa();
           s2.accendiLuceVerde();
           s3.accendiLuceRossa();
          s4.accendiLuceVerde();
           System.out.println(this);
   while(System.currentTimeMillis()<(tempo+s2.getTV()));
             stato=4; 
           break;
           //SITUAZIONE 4 qui il secondo semaforo ed il quarto passano a giallo e imposto il valore di cont=1 per far ritornare al caso iniziale che poi riportera il caso 1
         case 4:
            s1.accendiLuceRossa();
            s2.accendiLuceGialla();
            s4.accendiLuceGialla();
            s3.accendiLuceRossa();
           System.out.println(this);
   while(System.currentTimeMillis()<(tempo+s2.getTG()));
           stato=0; 
           cont=1;
           break;
}
}
}
//FUNZIONE PER STAMPARE
 public String toString(){
    String daStampare="";
      return s2.getLampadina(0)+"\t"+s1.getLampadina(0)+"\t"+s4.getLampadina(0)+"\t"+s3.getLampadina(0)+"\n"+s2.getLampadina(1)+"\t"+s1.getLampadina(1)+"\t"+s4.getLampadina(1)+"\t"+s3.getLampadina(1)+"\t"+"\n"+s2.getLampadina(2)+"\t"+s1.getLampadina(2)+"\t"+s4.getLampadina(2)+"\t"+s3.getLampadina(2);
  }
}