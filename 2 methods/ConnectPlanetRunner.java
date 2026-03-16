class ConnectPlanetRunner{
	public static void main(String[] args){

        ConnectPlanet connectPlanet = new ConnectPlanet();

        connectPlanet.login("Jnana", "mypassword123");
        connectPlanet.login(9876543210L);

    }
}