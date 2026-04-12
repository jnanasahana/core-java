class AirportExecutor{
public static void main(String[] args){
Airport a= new Airport();
Terminal t = new Terminal();
//a.terminal = t;
//a.airportID = "12";
//t.terminalid= 13;
a.createTerminal(t);
a.getAirportDetails();
System.out.println("ended");


}




}