class MediaNestRunner{
	
	public static void main(String[] args) {

        MediaNest mediaNest = new MediaNest();

        mediaNest.login("sanu", "12345");
        mediaNest.login(9876543210L);

    }
}