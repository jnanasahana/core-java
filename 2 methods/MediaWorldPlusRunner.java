class MediaWorldPlusRunner{
	public static void main(String[] args){

        MediaWorldPlus mediaWorldPlus = new MediaWorldPlus();

        mediaWorldPlus.login("Jnana", "mypassword123");
        mediaWorldPlus.login(9876543210L);
    }
}