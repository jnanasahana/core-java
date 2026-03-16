class PeopleWorldRunner{
	public static void main(String[] args){

        PeopleWorld peopleWorld = new PeopleWorld();

        peopleWorld.login("Jnana", "mypassword123");
        peopleWorld.login(9876543210L);

    }
}