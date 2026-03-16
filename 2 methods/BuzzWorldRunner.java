class BuzzWorldRunner{
	public static void main(String[] args){

        BuzzWorld buzzWorld = new BuzzWorld();

        buzzWorld.login("Jnana", "mypassword123");
        buzzWorld.login(9876543210L);

    }
}