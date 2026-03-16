class FriendLoopRunner{
	public static void main(String[] args){

        FriendLoop friendLoop = new FriendLoop();

        friendLoop.login("Jnana", "mypassword123");
        friendLoop.login(9876543210L);

    }
}