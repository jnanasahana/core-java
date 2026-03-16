class ChatArenaRunner{
	public static void main(String[] args){

        ChatArena chatArena = new ChatArena();

        chatArena.login("Jnana", "mypassword123");
        chatArena.login(9876543210L);

    }
}