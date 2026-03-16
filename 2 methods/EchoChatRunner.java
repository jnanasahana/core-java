class EchoChatRunner {

    public static void main(String[] args){

        EchoChat echoChat = new EchoChat();

        echoChat.login("Jnana", "mypassword123");
        echoChat.login(9876543210L);

    }
}