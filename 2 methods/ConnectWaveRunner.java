class ConnectWaveRunner{
	public static void main(String[] args){

        ConnectWave connectWave = new ConnectWave();

        connectWave.login("Jnana", "mypassword123");
        connectWave.login(9876543210L);

    }
}