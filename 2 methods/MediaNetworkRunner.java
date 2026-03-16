class MediaNetworkRunner{
	public static void main(String[] args){

        MediaNetwork mediaNetwork = new MediaNetwork();

        mediaNetwork.login("Jnana", "mypassword123");
        mediaNetwork.login(9876543210L);
    }
}