class MastodonRunner {

    public static void main(String[] args){

        Mastodon mastodon = new Mastodon();

        mastodon.login("Jnana", "mypassword123");
        mastodon.login(9876543210L);

    }
}