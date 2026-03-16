class PeoplePlanetRunner{
	public static void main(String[] args){

        PeoplePlanet peoplePlanet = new PeoplePlanet();

        peoplePlanet.login("Jnana", "mypassword123");
        peoplePlanet.login(9876543210L);

    }
}