class SocialWaveRunner{
	public static void main(String[] args){

        SocialWave socialWave = new SocialWave();

        socialWave.login("Jnana", "mypassword123");
        socialWave.login(9876543210L);

    }
}