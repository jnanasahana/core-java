class TalkNestRunner{
	
	public static void main(String[] args) {

        TalkNest talkNest = new TalkNest();
        talkNest.login("sanu", "12345");
        talkNest.login(9876543210L);

    }
	
}