class ChatPortRunner{
	public static void main(String[] args) {

        ChatPort chatPort = new ChatPort();

        chatPort.login("sanu", "12345");
        chatPort.login(9876543210L);

    }
}