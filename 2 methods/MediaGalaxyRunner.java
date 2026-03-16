class MediaGalaxyRunner{
	public static void main(String[] args){

        MediaGalaxy mediaGalaxy = new MediaGalaxy();

        mediaGalaxy.login("Jnana", "mypassword123");
        mediaGalaxy.login(9876543210L);
    }
}