class TalkArenaRunner{
	public static void main(String[] args){

        TalkArena talkArena = new TalkArena();

        talkArena.login("Jnana", "mypassword123");
        talkArena.login(9876543210L);

    }
}