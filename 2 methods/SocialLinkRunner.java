class SocialLinkRunner{
	public static void main(String[] args) {

        SocialLink socialLink = new SocialLink();

        socialLink.login("sanu", "12345");
        socialLink.login(9876543210L);

    }
}