class TalkPortalRunner{
	public static void main(String[] args) {

        TalkPortal talkPortal = new TalkPortal();

        talkPortal.login("sanu", "12345");
        talkPortal.login(9876543210L);

    }
}