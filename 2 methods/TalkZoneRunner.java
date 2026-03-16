class TalkZoneRunner{
	public static void main(String[] args) {

        TalkZone talkZone = new TalkZone();

        talkZone.login("sanu", "12345");
        talkZone.login(9876543210L);

    }
}