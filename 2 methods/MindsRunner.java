class MindsRunner{
	public static void main(String[] args){

        Minds minds = new Minds();

        minds.login("Jnana", "mypassword123");
        minds.login(9876543210L);

    }
}