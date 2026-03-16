class BuzzZoneRunner{
	
	public static void main(String[] args) {

        BuzzZone buzzZone = new BuzzZone();

        buzzZone.login("sanu", "12345");
        buzzZone.login(9876543210L);

    }
	
}