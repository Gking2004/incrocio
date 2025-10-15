class LampadaColo extends Lampadina{
	private final String  OFF  ="  ";
	 private int colore;
	
  private String[] colori={
    RED,//rosso
    YELLOW,//giallo
    GREEN//verde
  };

  public LampadaColo(int colore){
    super();
    this.colore=MieFunzioni.salvaIntSeInIntervallo(colore,0,(colori.length-1));
  }

  public  LampadaColo(boolean isAcceso,int colore){
    super(isAcceso);
    this.colore=MieFunzioni.salvaIntSeInIntervallo(colore,0,(colori.length-1));
  }
  
  public String toString(){
    if(isAcceso){
      return colori[colore];
    }
    //return super.toString();
		return (this.isAcceso)?this.colori[colore]:super.toString();
  }
}