class TrendLoopRunner{
	public static void main(String[] args){

        TrendLoop trendLoop = new TrendLoop();

        trendLoop.login("Jnana", "mypassword123");
        trendLoop.login(9876543210L);

    }
}