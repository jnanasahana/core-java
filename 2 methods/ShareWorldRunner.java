class ShareWorldRunner{
	public static void main(String[] args){

        ShareWorld shareWorld = new ShareWorld();

        shareWorld.login("Jnana", "mypassword123");
        shareWorld.login(9876543210L);

    }
}