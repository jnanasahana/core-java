class ShareSpaceRunner{
	public static void main(String[] args){

        ShareSpace shareSpace = new ShareSpace();

        shareSpace.login("Jnana", "mypassword123");
        shareSpace.login(9876543210L);

    }
}