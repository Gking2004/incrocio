class Semaforo extends Lampadina{
private int tRosso;
private int tGiallo;
private int tVerde;
private int tempi[]=new int[3];
int stato=0;
private LampadaColo luci[]=new LampadaColo[3];
//COSTRUTTORE
public Semaforo(int rosso,int giallo,int verde){
luci[0]=new LampadaColo(0);
luci[1]=new LampadaColo(1);
luci[2]=new LampadaColo(2);
setTempoRosso(rosso);
setTempoGiallo(giallo);
setTempoVerde(verde);
}
//FUNZIONE per settare il tempo della lampadina rossa
public void setTempoRosso(int tRosso){
this.tempi[0]=tRosso;//Qui assumo il valore in input del tempo del colore rosso
 tempi[0]=tempi[0]*1000;
}
//FUNZIONE per settare il tempo della lampadina gialla
public void setTempoGiallo(int tGiallo){
this.tempi[1]=tGiallo;//Qui assumo il valore in input del tempo del colore giallo
 tempi[1]=tempi[1]*1000;
}
//FUNZIONE per settare il tempo della lampadina verde
public void setTempoVerde(int tVerde){
this.tempi[2]=tVerde;//Qui assumo il valore in input del tempo del colore verde
 tempi[2]=tempi[2]*1000;
}
//FUNZIONE toString per stampare
 public String toString(){
    String daStampare="";
    for(int i=0;i<tempi.length;i++){
      daStampare=daStampare+luci[i]+"\n";
    }
    return daStampare;
  }
//FUNZIONE per attivare il semaforo
public void attivaSemaforo(){
 long tempo;//Tempo corrente
    while(true){
      tempo=System.currentTimeMillis();
      switch(stato){
        case 0:
          accendiLuceRossa();
            System.out.println(this);
          while(System.currentTimeMillis()<(tempo+tempi[0]));
          stato=2;
          break;
        case 1:
          accendiLuceGialla();
            System.out.println(this);
          while(System.currentTimeMillis()<(tempo+tempi[1])){
          }
          stato=0;
          break;
        case 2:
          accendiLuceVerde();
            System.out.println(this);
          while(System.currentTimeMillis()<(tempo+tempi[2])){
          }
          stato=1;
          break;
      }
    }
  }
 //FUNZIONE per accendere una delle tre luci del semaforo   
 protected void accendiLuceRossa(){
    System.out.print(pulisciSchermo);
    this.luci[0].accendi();
    this.luci[1].spegni();
    this.luci[2].spegni();
  }

 protected void accendiLuceGialla(){
    System.out.print(pulisciSchermo);
    this.luci[0].spegni();
    this.luci[1].accendi();
    this.luci[2].spegni();
  }

  protected void accendiLuceVerde(){
    System.out.print(pulisciSchermo);
    this.luci[0].spegni();
    this.luci[1].spegni();
    this.luci[2].accendi();
  }
 public int getTR(){
    return this.tempi[0];
  }

  public int getTG(){
    return this.tempi[1];
  }

  public int getTV(){
    return this.tempi[2];
  }
 public LampadaColo getLampadina(int i){
    return this.luci[i];
  }
}