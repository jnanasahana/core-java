class FriendWorldPlusRunner{
	public static void main(String[] args){

        FriendWorldPlus friendWorldPlus = new FriendWorldPlus();

        friendWorldPlus.login("Jnana", "mypassword123");
        friendWorldPlus.login(9876543210L);
    }
}