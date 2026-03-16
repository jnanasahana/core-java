class RedditRunner{
	public static void main(String[] args){
		Reddit reddit = new Reddit();
		reddit.login("Jnana", "mypassword123");
		reddit.login(9876543210L);
	}
}