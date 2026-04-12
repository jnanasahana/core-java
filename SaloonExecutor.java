class SaloonExecutor{
	public static void main(String[] args){
Saloon sa= new Saloon();
Service ser= new Service();
sa.saloonName="Fintech" ;
ser.serviceName = "HairCut";

sa.serviceName=ser;

sa.getSaloonDetails();
          	    System.out.println("Ended");


	}


}