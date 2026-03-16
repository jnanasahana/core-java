class ChatStreamRunner{
	public static void main(String[] args){

        ChatStream chatStream = new ChatStream();

        chatStream.login("Jnana", "mypassword123");
        chatStream.login(9876543210L);

    }
}