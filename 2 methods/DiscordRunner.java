class DiscordRunner{
	public static void main(String[] args){
		Discord discord = new Discord();
		discord.login("Jnana", "mypassword123");
		discord.login(9876543210L);
	}
}