class SocialNetworkPlusRunner {

    public static void main(String[] args){

        SocialNetworkPlus socialNetworkPlus = new SocialNetworkPlus();

        socialNetworkPlus.login("Jnana", "mypassword123");
        socialNetworkPlus.login(9876543210L);
    }
}