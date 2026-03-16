class LinkTalkRunner{
	public static void main(String[] args){

        LinkTalk linkTalk = new LinkTalk();

        linkTalk.login("Jnana", "mypassword123");
        linkTalk.login(9876543210L);

    }
}