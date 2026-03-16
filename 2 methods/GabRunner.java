class GabRunner{
	public static void main(String[] args){

        Gab gab = new Gab();

        gab.login("Jnana", "mypassword123");
        gab.login(9876543210L);

    }
}