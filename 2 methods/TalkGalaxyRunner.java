class TalkGalaxyRunner{
	public static void main(String[] args){

        TalkGalaxy talkGalaxy = new TalkGalaxy();

        talkGalaxy.login("Jnana", "mypassword123");
        talkGalaxy.login(9876543210L);

    }
}