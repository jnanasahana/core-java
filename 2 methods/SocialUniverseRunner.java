class SocialUniverseRunner{
	public static void main(String[] args){

        SocialUniverse socialUniverse = new SocialUniverse();

        socialUniverse.login("Jnana", "mypassword123");
        socialUniverse.login(9876543210L);
    }
}