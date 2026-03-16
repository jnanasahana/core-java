class MediaHubPlusRunner{
	public static void main(String[] args) {

        MediaHubPlus mediaHubPlus = new MediaHubPlus();

        mediaHubPlus.login("sanu", "12345");
        mediaHubPlus.login(9876543210L);

    }
}