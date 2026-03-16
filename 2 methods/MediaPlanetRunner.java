class MediaPlanetRunner{
	public static void main(String[] args){

        MediaPlanet mediaPlanet = new MediaPlanet();

        mediaPlanet.login("Jnana", "mypassword123");
        mediaPlanet.login(9876543210L);

    }
}