class StorySphereRunner{
	public static void main(String[] args){

        StorySphere storySphere = new StorySphere();

        storySphere.login("Jnana", "mypassword123");
        storySphere.login(9876543210L);

    }
}