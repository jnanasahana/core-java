class ConnectGridRunner{
	public static void main(String[] args) {

        ConnectGrid connectGrid = new ConnectGrid();

        connectGrid.login("sanu", "12345");
        connectGrid.login(9876543210L);

    }
}