class SocialGridRunner{
	public static void main(String[] args) {

        SocialGrid socialGrid = new SocialGrid();

        socialGrid.login("sanu", "12345");
        socialGrid.login(9876543210L);

    }
}