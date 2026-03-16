class MediaBridgeRunner{
	
	public static void main(String[] args) {

        MediaBridge mediaBridge = new MediaBridge();
        mediaBridge.login("sanu", "12345");
        mediaBridge.login(9876543210L);

    }
}