class ConnectWorldPlusRunner{
	public static void main(String[] args){

        ConnectWorldPlus connectWorldPlus = new ConnectWorldPlus();

        connectWorldPlus.login("Jnana", "mypassword123");
        connectWorldPlus.login(9876543210L);
    }
}