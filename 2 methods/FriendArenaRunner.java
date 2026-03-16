class FriendArenaRunner{
	public static void main(String[] args){

        FriendArena friendArena = new FriendArena();

        friendArena.login("Jnana", "mypassword123");
        friendArena.login(9876543210L);

    }
}