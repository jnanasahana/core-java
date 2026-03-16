class ChatGalaxyRunner {

    public static void main(String[] args){

        ChatGalaxy chatGalaxy = new ChatGalaxy();

        chatGalaxy.login("Jnana", "mypassword123");
        chatGalaxy.login(9876543210L);

    }

}