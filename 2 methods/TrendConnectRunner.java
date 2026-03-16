class TrendConnectRunner{
	public static void main(String[] args){

        TrendConnect trendConnect = new TrendConnect();

        trendConnect.login("Jnana", "mypassword123");
        trendConnect.login(9876543210L);

    }
}