class ChatVerseRunner {

    public static void main(String[] args){

        ChatVerse chatVerse = new ChatVerse();

        chatVerse.login("Jnana", "mypassword123");
        chatVerse.login(9876543210L);

    }
}