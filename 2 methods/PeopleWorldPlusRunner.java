class PeopleWorldPlusRunner{
	public static void main(String[] args){

        PeopleWorldPlus peopleWorldPlus = new PeopleWorldPlus();

        peopleWorldPlus.login("Jnana", "mypassword123");
        peopleWorldPlus.login(9876543210L);
    }
}