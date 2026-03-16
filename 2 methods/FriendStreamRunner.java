class FriendStreamRunner{
	public static void main(String[] args){

        FriendStream friendStream = new FriendStream();

        friendStream.login("Jnana", "mypassword123");
        friendStream.login(9876543210L);

    }
}