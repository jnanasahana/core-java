class FriendSpaceRunner{
	public static void main(String[] args){

        FriendSpace friendSpace = new FriendSpace();

        friendSpace.login("Jnana", "mypassword123");
        friendSpace.login(9876543210L);

    }
}