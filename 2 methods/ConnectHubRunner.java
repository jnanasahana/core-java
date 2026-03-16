class ConnectHubRunner{
	public static void main(String[] args){

        ConnectHub connectHub = new ConnectHub();

        connectHub.login("Jnana", "mypassword123");
        connectHub.login(9876543210L);

    }
}