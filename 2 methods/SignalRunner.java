class SignalRunner{
	public static void main(String[] args){
		Signal signal = new Signal();
		signal.login("Jnana", "mypassword123");
		signal.login(9876543210L);
	}
}