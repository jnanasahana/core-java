class RumbleRunner{
	public static void main(String[] args){

        Rumble rumble = new Rumble();

        rumble.login("Jnana", "mypassword123");
        rumble.login(9876543210L);

    }
}