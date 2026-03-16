class ChatBridgeRunner{
	public static void main(String[] args){

        ChatBridge chatBridge = new ChatBridge();

        chatBridge.login("Jnana", "mypassword123");
        chatBridge.login(9876543210L);

    }
}