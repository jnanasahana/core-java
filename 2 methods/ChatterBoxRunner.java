class ChatterBoxRunner{
	public static void main(String[] args){

        ChatterBox chatterBox = new ChatterBox();

        chatterBox.login("Jnana", "mypassword123");
        chatterBox.login(9876543210L);

    }
}