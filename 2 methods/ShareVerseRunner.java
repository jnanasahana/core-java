class ShareVerseRunner{
	public static void main(String[] args){

        ShareVerse shareVerse = new ShareVerse();

        shareVerse.login("Jnana", "mypassword123");
        shareVerse.login(9876543210L);

    }
}