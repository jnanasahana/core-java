class MediaPulseRunner{
	public static void main(String[] args){

        MediaPulse mediaPulse = new MediaPulse();

        mediaPulse.login("Jnana", "mypassword123");
        mediaPulse.login(9876543210L);

    }
}