class ShareNetworkRunner{
	public static void main(String[] args){

        ShareNetwork shareNetwork = new ShareNetwork();

        shareNetwork.login("Jnana", "mypassword123");
        shareNetwork.login(9876543210L);

    }
}