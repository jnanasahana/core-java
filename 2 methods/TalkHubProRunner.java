class TalkHubProRunner{
	public static void main(String[] args){

        TalkHubPro talkHubPro = new TalkHubPro();

        talkHubPro.login("Jnana", "mypassword123");
        talkHubPro.login(9876543210L);

    }
}