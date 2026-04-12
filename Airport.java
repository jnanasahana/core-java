class Airport{
String airportID;
Terminal terminal;

/*Airport(int airportID ,Terminal terminal ){
	this.airportID = airportID;
	this.terminal= terminal;
	
	
}*/

public void getAirportDetails(){
System.out.println("Airport method invokes");
  System.out.println("Airport Id is "+airportID);
  terminal.getTerminalDetails();



}
 public boolean createTerminal(Terminal terminal){
	this.terminal    =terminal;
	return true;
	
}



}