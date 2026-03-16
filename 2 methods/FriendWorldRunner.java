class FriendWorldRunner{
	public static void main(String[] args) {

        FriendWorld friendWorld = new FriendWorld();

        friendWorld.login("sanu", "12345");
        friendWorld.login(9876543210L);

    }
}