class BuzzArenaRunner{
	public static void main(String[] args){

        BuzzArena buzzArena = new BuzzArena();

        buzzArena.login("Jnana", "mypassword123");
        buzzArena.login(9876543210L);

    }
}