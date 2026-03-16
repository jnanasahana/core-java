class SnapWorldRunner{
	public static void main(String[] args){

        SnapWorld snapWorld = new SnapWorld();

        snapWorld.login("Jnana", "mypassword123");
        snapWorld.login(9876543210L);

    }
}