class SnapWorldPlusRunner{
	public static void main(String[] args){

        SpotShare spotShare = new SpotShare();

        spotShare.login("Jnana", "mypassword123");
        spotShare.login(9876543210L);
    }
}