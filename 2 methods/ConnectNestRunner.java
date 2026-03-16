class ConnectNestRunner{
	
	public static void main(String[] args) {

        ConnectNest connectNest = new ConnectNest();

        connectNest.login("sanu", "12345");
        connectNest.login(9876543210L);

    }
	
}