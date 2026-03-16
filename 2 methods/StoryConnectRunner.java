class StoryConnectRunner{
	public static void main(String[] args){

        StoryConnect storyConnect = new StoryConnect();

        storyConnect.login("Jnana", "mypassword123");
        storyConnect.login(9876543210L);

    }
}