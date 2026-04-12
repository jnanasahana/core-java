class Playstore{
	
	int PlaystoreId;
	Application application;
	
	public void getPlaystoreInfo(){
		
		System.out.println("Playstore details are...");
		System.out.println("PlaystoreId"+ PlaystoreId);
		
		application.getApplicationInfo();
	}
}