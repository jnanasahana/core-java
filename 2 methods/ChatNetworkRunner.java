class ChatNetworkRunner{
	public static void main(String[] args){

        ChatNetwork chatNetwork = new ChatNetwork();

        chatNetwork.login("Jnana", "mypassword123");
        chatNetwork.login(9876543210L);

    }
}