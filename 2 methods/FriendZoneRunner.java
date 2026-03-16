class FriendZoneRunner{
	public static void main(String[] args){

        FriendZone friendZone = new FriendZone();

        friendZone.login("Jnana", "mypassword123");
        friendZone.login(9876543210L);

    }
}