class PeopleConnectRunner{
	
	public static void main(String[] args) {

        PeopleConnect peopleConnect = new PeopleConnect();
        peopleConnect.login("sanu", "12345");
        peopleConnect.login(9876543210L);

    }
	
}