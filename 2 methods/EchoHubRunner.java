class EchoHubRunner{
	public static void main(String[] args){

        EchoHub echoHub = new EchoHub();

        echoHub.login("Jnana", "mypassword123");
        echoHub.login(9876543210L);

    }
}