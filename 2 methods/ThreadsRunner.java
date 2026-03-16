class ThreadsRunner{
	public static void main(String[] args){
		Threads threads = new Threads();
		threads.login("Jnana", "mypassword123");
		threads.login(9876543210L);
	}
}