class TalkWorldPlusRunner{
	public static void main(String[] args){

        TalkWorldPlus talkWorldPlus = new TalkWorldPlus();

        talkWorldPlus.login("Jnana", "mypassword123");
        talkWorldPlus.login(9876543210L);
    }
}