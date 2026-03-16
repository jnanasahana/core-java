class TalkHubRunner{
	public static void main(String[] args){

        TalkHub talkHub = new TalkHub();

        talkHub.login("Jnana", "mypassword123");
        talkHub.login(9876543210L);

    }
}