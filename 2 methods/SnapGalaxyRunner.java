class SnapGalaxyRunner{
	public static void main(String[] args){

        SnapGalaxy snapGalaxy = new SnapGalaxy();

        snapGalaxy.login("Jnana", "mypassword123");
        snapGalaxy.login(9876543210L);
    }
}