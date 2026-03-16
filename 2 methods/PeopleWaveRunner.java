class PeopleWaveRunner{
	public static void main(String[] args){

        PeopleWave peopleWave = new PeopleWave();

        peopleWave.login("Jnana", "mypassword123");
        peopleWave.login(9876543210L);

    }
}