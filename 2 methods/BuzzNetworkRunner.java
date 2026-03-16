class BuzzNetworkRunner{
	public static void main(String[] args){

        BuzzNetwork buzzNetwork = new BuzzNetwork();

        buzzNetwork.login("Jnana", "mypassword123");
        buzzNetwork.login(9876543210L);

    }
}