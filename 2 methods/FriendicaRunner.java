class FriendicaRunner {

    public static void main(String[] args){

        Friendica friendica = new Friendica();

        friendica.login("Jnana", "mypassword123");
        friendica.login(9876543210L);

    }
}