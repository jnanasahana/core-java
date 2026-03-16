class PeopleNetRunner{
	public static void main(String[] args){

        PeopleNet peopleNet = new PeopleNet();

        peopleNet.login("Jnana", "mypassword123");
        peopleNet.login(9876543210L);

    }
}