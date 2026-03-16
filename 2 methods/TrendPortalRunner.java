class TrendPortalRunner{
	
	public static void main(String[] args) {

        TrendPortal trendPortal = new TrendPortal();

        trendPortal.login("sanu", "12345");
        trendPortal.login(9876543210L);

    }
	
}