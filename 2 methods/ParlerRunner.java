class ParlerRunner{
	public static void main(String[] args){

        Parler parler = new Parler();

        parler.login("Jnana", "mypassword123");
        parler.login(9876543210L);

    }
}