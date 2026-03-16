class WhatsAppRunner{
	public static void main(String[] args){
		WhatsApp whatsapp = new WhatsApp();
		whatsapp.login("Jnana", "mypassword123");
		whatsapp.login(9876543210L);
	}
}