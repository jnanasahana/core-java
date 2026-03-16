class SocialBridgeRunner{
	public static void main(String[] args){

        SocialBridge socialBridge = new SocialBridge();

        socialBridge.login("Jnana", "mypassword123");
        socialBridge.login(9876543210L);

    }
}