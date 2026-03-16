class InstagramRunner{

    public static void main(String[] args){

        Instagram instagram = new Instagram();   // object creation

        instagram.login("Jnana", "mypassword123");
        instagram.login(9876543210L);

    }
}