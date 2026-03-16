class ChatConnectRunner{
	public static void main(String[] args){

        ChatConnect chatConnect = new ChatConnect();

        chatConnect.login("Jnana", "mypassword123");
        chatConnect.login(9876543210L);

    }
}