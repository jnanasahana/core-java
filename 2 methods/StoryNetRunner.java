class StoryNetRunner{
	public static void main(String[] args){

        StoryNet storyNet = new StoryNet();

        storyNet.login("Jnana", "mypassword123");
        storyNet.login(9876543210L);

    }
}