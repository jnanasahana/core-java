class TalkUniverseRunner{
	public static void main(String[] args){

        TalkUniverse talkUniverse = new TalkUniverse();

        talkUniverse.login("Jnana", "mypassword123");
        talkUniverse.login(9876543210L);
    }
}