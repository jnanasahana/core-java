class BuzzUniverseRunner{
	public static void main(String[] args){

        BuzzUniverse buzzUniverse = new BuzzUniverse();

        buzzUniverse.login("Jnana", "mypassword123");
        buzzUniverse.login(9876543210L);
    }
}