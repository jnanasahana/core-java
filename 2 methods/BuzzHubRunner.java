class BuzzHubRunner{
	
	public static void main(String[] args){

        BuzzHub buzzHub = new BuzzHub();

        buzzHub.login("sanu", "12345");
        buzzHub.login(9876543210L);

    }
	
}