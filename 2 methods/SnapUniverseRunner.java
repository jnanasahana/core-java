class SnapUniverseRunner{
	public static void main(String[] args){

        SnapUniverse snapUniverse = new SnapUniverse();

        snapUniverse.login("Jnana", "mypassword123");
        snapUniverse.login(9876543210L);
    }
}