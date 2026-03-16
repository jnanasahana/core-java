class PeopleGalaxyRunner{
	public static void main(String[] args){

        PeopleGalaxy peopleGalaxy = new PeopleGalaxy();

        peopleGalaxy.login("Jnana", "mypassword123");
        peopleGalaxy.login(9876543210L);
    }
}