class MediaGridRunner{
	public static void main(String[] args) {

        MediaGrid mediaGrid = new MediaGrid();

        mediaGrid.login("sanu", "12345");
        mediaGrid.login(9876543210L);

    }
}