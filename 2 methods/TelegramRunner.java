class TelegramRunner{
	public static void main(String[] args){
		Telegram telegram = new Telegram();
		telegram.login("Jnana", "mypassword123");
		telegram.login(9876543210L);
	}
}