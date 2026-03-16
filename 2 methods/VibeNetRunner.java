class VibeNetRunner{
	public static void main(String[] args){

        VibeNet vibeNet = new VibeNet();

        vibeNet.login("Jnana", "mypassword123");
        vibeNet.login(9876543210L);

    }
}