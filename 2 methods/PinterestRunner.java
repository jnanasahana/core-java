class PinterestRunner{
	public static void main(String[] args){
		Pinterest pinterest = new Pinterest();
		pinterest.login("Jnana", "mypassword123");
		pinterest.login(9876543210L);
	}
}