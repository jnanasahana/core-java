class PeopleArenaPlusRunner {

    public static void main(String[] args){

        PeopleArenaPlus peopleArenaPlus = new PeopleArenaPlus();

        peopleArenaPlus.login("sanu", "12345");
        peopleArenaPlus.login(9876543210L);

    }

}