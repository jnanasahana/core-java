class ChatWorldRunner{
	public static void main(String[] args){

        ChatWorld chatWorld = new ChatWorld();

        chatWorld.login("Jnana", "mypassword123");
        chatWorld.login(9876543210L);

    }
}