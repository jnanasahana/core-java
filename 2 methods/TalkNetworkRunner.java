class TalkNetworkRunner{
	public static void main(String[] args){

        TalkNetwork talkNetwork = new TalkNetwork();

        talkNetwork.login("Jnana", "mypassword123");
        talkNetwork.login(9876543210L);

    }
}