class ConnectUniverseRunner{
	public static void main(String[] args){

        ConnectUniverse connectUniverse = new ConnectUniverse();

        connectUniverse.login("Jnana", "mypassword123");
        connectUniverse.login(9876543210L);
    }
}