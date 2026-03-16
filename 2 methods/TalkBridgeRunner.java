class TalkBridgeRunner{
	public static void main(String[] args){

        TalkBridge talkBridge = new TalkBridge();

        talkBridge.login("Jnana", "mypassword123");
        talkBridge.login(9876543210L);

    }
}