class MediaPortalRunner {

    public static void main(String[] args) {

        MediaPortal media = new MediaPortal();

        media.login("sanu", "12345");
        media.login(9876543210L);

    }

}