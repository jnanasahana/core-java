class ChatNestRunner{
	
	public static void main(String[] args) {

        ChatNest chatNest = new ChatNest();
        chatNest.login("sanu", "12345");
        chatNest.login(9876543210L);

    }
	
}