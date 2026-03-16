class ChatLoopRunner{
	public static void main(String[] args){

        ChatLoop chatLoop = new ChatLoop();

        chatLoop.login("Jnana", "mypassword123");
        chatLoop.login(9876543210L);

    }
}