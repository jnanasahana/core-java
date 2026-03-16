class TikTokRunner{
	public static void main(String[] args){
		TikTok tikTok = new TikTok();
		tikTok.login("Jnana", "mypassword123");
		tikTok.login(9876543210L);
	}
}