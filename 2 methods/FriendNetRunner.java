class FriendNetRunner{
	
	public static void main(String[] args){

        FriendNet friendNet = new FriendNet();

        friendNet.login("sanu", "12345");
        friendNet.login(9876543210L);

    }
	
}