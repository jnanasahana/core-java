class SocialArenaRunner{
	public static void main(String[] args){

        SocialArena socialArena = new SocialArena();

        socialArena.login("Jnana", "mypassword123");
        socialArena.login(9876543210L);

    }
}