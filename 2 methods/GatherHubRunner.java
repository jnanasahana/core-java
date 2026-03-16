class GatherHubRunner{
	
	public static void main(String[] args){

        GatherHub gatherHub = new GatherHub();
        gatherHub.login("sanu", "12345");
        gatherHub.login(9876543210L);

    }
	
}