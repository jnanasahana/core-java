class SnapLinkRunner{
	
	public static void main(String[] args) {

        SnapLink snapLink = new SnapLink();

        snapLink.login("sanu", "12345");
        snapLink.login(9876543210L);

    }
}