class UnityTalkRunner{
	public static void main(String[] args){

        UnityTalk unityTalk = new UnityTalk();

        unityTalk.login("Jnana", "mypassword123");
        unityTalk.login(9876543210L);
    }
}