class PeopleHubRunner{
	public static void main(String[] args){

        PeopleHub peopleHub = new PeopleHub();
        peopleHub.login("sanu", "12345");
        peopleHub.login(9876543210L);

    }
}