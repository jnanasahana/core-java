class SnapConnectRunner{
	public static void main(String[] args){

        SnapConnect snapConnect = new SnapConnect();

        snapConnect.login("Jnana", "mypassword123");
        snapConnect.login(9876543210L);

    }
}