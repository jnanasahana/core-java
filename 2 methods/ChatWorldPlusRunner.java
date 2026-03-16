class ChatWorldPlusRunner{
	public static void main(String[] args){

        ChatWorldPlus chatWorldPlus = new ChatWorldPlus();

        chatWorldPlus.login("Jnana", "mypassword123");
        chatWorldPlus.login(9876543210L);
    }
}