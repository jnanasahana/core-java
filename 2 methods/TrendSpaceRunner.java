class TrendSpaceRunner{
	public static void main(String[] args){

        BuzzTalk buzzTalk = new BuzzTalk();

        buzzTalk.login("Jnana", "mypassword123");
        buzzTalk.login(9876543210L);

    }
}