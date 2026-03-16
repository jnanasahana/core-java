class BuzzWorldPlusRunner{
	public static void main(String[] args){

        BuzzWorldPlus buzzWorldPlus = new BuzzWorldPlus();

        buzzWorldPlus.login("Jnana", "mypassword123");
        buzzWorldPlus.login(9876543210L);
    }
}