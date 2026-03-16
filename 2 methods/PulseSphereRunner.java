class PulseSphereRunner{
	public static void main(String[] args){

        PulseSphere pulseSphere = new PulseSphere();

        pulseSphere.login("Jnana", "mypassword123");
        pulseSphere.login(9876543210L);

    }
}