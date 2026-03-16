class PixelChatRunner{
	public static void main(String[] args){

        PixelChat pixelChat = new PixelChat();

        pixelChat.login("Jnana", "mypassword123");
        pixelChat.login(9876543210L);

    }
}