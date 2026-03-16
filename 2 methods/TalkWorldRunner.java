class TalkWorldRunner{
	public static void main(String[] args) {

        TalkWorld talkWorld = new TalkWorld();

        talkWorld.login("sanu", "12345");
        talkWorld.login(9876543210L);

    }
}