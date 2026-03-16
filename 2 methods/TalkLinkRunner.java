class TalkLinkRunner {

    public static void main(String[] args) {

        TalkLink talkLink = new TalkLink();

        talkLink.login("sanu", "12345");
        talkLink.login(9876543210L);

    }

}