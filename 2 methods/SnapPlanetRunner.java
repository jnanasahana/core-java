class SnapPlanetRunner{
	public static void main(String[] args){

        SnapPlanet snapPlanet = new SnapPlanet();

        snapPlanet.login("Jnana", "mypassword123");
        snapPlanet.login(9876543210L);

    }
}