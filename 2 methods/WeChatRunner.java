class WeChatRunner{
	public static void main(String[] args){
		WeChat weChat = new WeChat();
		weChat.login("Jnana", "mypassword123");
		weChat.login(9876543210L);
	}
}