class Lampadina extends Colori{
 protected boolean isAcceso;

  public Lampadina(){
    this.isAcceso=false;
  }
  
  public Lampadina(boolean stato){
    this.isAcceso=stato;
  }
  
  public void accendi(){
    this.isAcceso=true;
  }

  public void spegni(){
    this.isAcceso=false;
  }

  public boolean getStato(){
    return this.isAcceso;
  }

	public void switchStato(){
		this.isAcceso=!this.isAcceso;
		}
	

  public String toString(){
    String daStampare="\u26AB";
    if(isAcceso){
      daStampare="\uD83D\uDCA1";
    }
    return daStampare;
  }
}