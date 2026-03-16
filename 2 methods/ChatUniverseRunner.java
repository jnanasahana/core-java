class ChatUniverseRunner{
	public static void main(String[] args){

        ChatUniverse chatUniverse = new ChatUniverse();

        chatUniverse.login("Jnana", "mypassword123");
        chatUniverse.login(9876543210L);
    }
}