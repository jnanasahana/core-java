class StoryLoopRunner{
	
	public static void main(String[] args){

        StoryLoop storyLoop = new StoryLoop();
        storyLoop.login("sanu", "12345");
        storyLoop.login(9876543210L);

    }
	
}