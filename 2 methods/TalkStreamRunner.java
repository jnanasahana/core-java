class TalkStreamRunner{
	
	public static void main(String[] args) {

        TalkStream talkStream = new TalkStream();
        talkStream.login("sanu", "12345");
        talkStream.login(9876543210L);

    }
	
}