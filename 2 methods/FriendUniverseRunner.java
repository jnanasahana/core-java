class FriendUniverseRunner{
	public static void main(String[] args){

        FriendUniverse friendUniverse = new FriendUniverse();

        friendUniverse.login("Jnana", "mypassword123");
        friendUniverse.login(9876543210L);
    }
}