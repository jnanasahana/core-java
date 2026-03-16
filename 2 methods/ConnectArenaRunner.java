class ConnectArenaRunner{
	
	public static void main(String[] args) {

        ConnectArena connectArena = new ConnectArena();
        connectArena.login("sanu", "12345");
        connectArena.login(9876543210L);

    }
	
}