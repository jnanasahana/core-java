class BlueSkyRunner{
	public static void main(String[] args){

        BlueSky blueSky = new BlueSky();

        blueSky.login("Jnana", "mypassword123");
        blueSky.login(9876543210L);

    }
}