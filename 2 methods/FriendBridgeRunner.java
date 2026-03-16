class FriendBridgeRunner{
	public static void main(String[] args) {

        FriendBridge friendBridge = new FriendBridge();

        friendBridge.login("sanu", "12345");
        friendBridge.login(9876543210L);

    }
}