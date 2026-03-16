class SocialSphereRunner{
	public static void main(String[] args){

        SocialSphere socialSphere = new SocialSphere();

        socialSphere.login("Jnana", "mypassword123");
        socialSphere.login(9876543210L);

    }
}