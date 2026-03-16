class SnapArenaRunner{
	public static void main(String[] args){

        SnapArena snapArena = new SnapArena();

        snapArena.login("Jnana", "mypassword123");
        snapArena.login(9876543210L);

    }
}