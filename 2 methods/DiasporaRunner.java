class DiasporaRunner{
	public static void main(String[] args){

        Diaspora diaspora = new Diaspora();

        diaspora.login("Jnana", "mypassword123");
        diaspora.login(9876543210L);

    }
}