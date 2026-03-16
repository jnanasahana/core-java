class MediaUniverseRunner{
	public static void main(String[] args){

        MediaUniverse mediaUniverse = new MediaUniverse();

        mediaUniverse.login("Jnana", "mypassword123");
        mediaUniverse.login(9876543210L);
    }
}