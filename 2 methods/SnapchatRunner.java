class SnapchatRunner{
	public static void main(String[] args){
		Snapchat snapchat = new Snapchat();
		snapchat.login("Jnana", "mypassword123");
		snapchat.login(9876543210L);
	}
}