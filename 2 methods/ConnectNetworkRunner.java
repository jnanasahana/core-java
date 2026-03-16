class ConnectNetworkRunner{
	public static void main(String[] args){

        ConnectNetwork connectNetwork = new ConnectNetwork();

        connectNetwork.login("Jnana", "mypassword123");
        connectNetwork.login(9876543210L);

    }
}