class ConnectPointRunner{
	public static void main(String[] args) {

        ConnectPoint connectPoint = new ConnectPoint();

        connectPoint.login("sanu", "12345");
        connectPoint.login(9876543210L);

    }
}