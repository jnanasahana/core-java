class SocialDockRunner{
	public static void main(String[] args) {

        SocialDock socialDock = new SocialDock();

        socialDock.login("sanu", "12345");
        socialDock.login(9876543210L);

    }
}