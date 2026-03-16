class TribeChatRunner{
	public static void main(String[] args){

        TribeChat tribeChat = new TribeChat();

        tribeChat.login("Jnana", "mypassword123");
        tribeChat.login(9876543210L);
    }
}