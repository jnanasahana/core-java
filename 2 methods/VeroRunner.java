class VeroRunner{
	public static void main(String[] args){

        Vero vero = new Vero();

        vero.login("Jnana", "mypassword123");
        vero.login(9876543210L);

    }
}