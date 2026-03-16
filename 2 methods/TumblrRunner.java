class TumblrRunner{
	public static void main(String[] args){
		Tumblr tumblr = new Tumblr();
		tumblr.login("Jnana", "mypassword123");
		tumblr.login(9876543210L);
	}
}