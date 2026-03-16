class LinkedinRunner{
	public static void main(String[] args){
		Linkedin linkedin = new Linkedin();
		linkedin.login("Jnana", "mypassword123");
		linkedin.login(9876543210L);
	}
}