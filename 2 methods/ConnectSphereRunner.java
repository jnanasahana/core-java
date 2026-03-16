class ConnectSphereRunner{
	public static void main(String[] args){

        ConnectSphere connectSphere = new ConnectSphere();

        connectSphere.login("Jnana", "mypassword123");
        connectSphere.login(9876543210L);

    }
}