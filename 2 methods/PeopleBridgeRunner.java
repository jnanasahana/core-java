class PeopleBridgeRunner{
	public static void main(String[] args){

        PeopleBridge peopleBridge = new PeopleBridge();

        peopleBridge.login("Jnana", "mypassword123");
        peopleBridge.login(9876543210L);

    }
}