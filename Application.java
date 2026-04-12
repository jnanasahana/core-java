class Application{
	
	int applicationId;
	double version;
	String updatedon;
	String downloads;
	String requiredOS;
	int Inapppurchases;
	String Offeredby;
	String Releasedon;
	
	public void getApplicationInfo(){
		
		System.out.println("Application details are...");
		System.out.println("Application Application Id"+ applicationId);
		System.out.println("Application Application version"+ version);
		System.out.println("Application Application updated on"+ updatedon);
		System.out.println("Application Application downloads"+ downloads);
		System.out.println("Application Application required OS"+ requiredOS);
		System.out.println("Application Application In purchases"+ Inapppurchases);
		System.out.println("Application Application Offered by"+ Offeredby);
		System.out.println("Application Application Released on"+ Releasedon);
		
	}
}