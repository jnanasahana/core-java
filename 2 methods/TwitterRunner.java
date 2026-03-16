class TwitterRunner{
	public static void main(String[] args){
		Twitter twitter = new Twitter();
		twitter.login("Jnana", "mypassword123");
		twitter.login(9876543210L);
	}
}