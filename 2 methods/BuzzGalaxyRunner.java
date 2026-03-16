class BuzzGalaxyRunner{
	public static void main(String[] args){

        BuzzGalaxy buzzGalaxy = new BuzzGalaxy();

        buzzGalaxy.login("Jnana", "mypassword123");
        buzzGalaxy.login(9876543210L);

    }
}