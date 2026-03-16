class PeopleNetworkRunner{
	
	public static void main(String[] args){

        PeopleNetwork peopleNetwork = new PeopleNetwork();

        peopleNetwork.login("Jnana", "mypassword123");
        peopleNetwork.login(9876543210L);
    }
}