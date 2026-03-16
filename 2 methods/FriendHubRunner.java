class FriendHubRunner{
	public static void main(String[] args){

        FriendHub friendHub = new FriendHub();

        friendHub.login("Jnana", "mypassword123");
        friendHub.login(9876543210L);

    }
}