class FriendNetworkRunner{
	public static void main(String[] args){

        FriendNetwork friendNetwork = new FriendNetwork();

        friendNetwork.login("Jnana", "mypassword123");
        friendNetwork.login(9876543210L);

    }
}