class TalkVerseRunner{
	public static void main(String[] args){

        TalkVerse talkVerse = new TalkVerse();

        talkVerse.login("Jnana", "mypassword123");
        talkVerse.login(9876543210L);

    }
}