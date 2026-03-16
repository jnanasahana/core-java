class PulseChatRunner{
	public static void main(String[] args){

        PulseChat pulseChat = new PulseChat();

        pulseChat.login("Jnana", "mypassword123");
        pulseChat.login(9876543210L);
    }
}