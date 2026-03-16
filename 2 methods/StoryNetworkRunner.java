class StoryNetworkRunner{
	public static void main(String[] args){

        StoryNetwork storyNetwork = new StoryNetwork();

        storyNetwork.login("Jnana", "mypassword123");
        storyNetwork.login(9876543210L);
    }
}