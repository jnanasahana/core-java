class Spotify {

    String artistName[] = new String[10];
    int index;

    public boolean addartistName(String artist) {

        boolean isAdded = false;

        if (index < artistName.length) {

            if (artist != null && !artist.isEmpty()) {
                artistName[index++] = artist;
                isAdded = true;
            } else {
                System.out.println("Artist name is invalid");
            }

        } else {
            System.out.println("Spotify is full...");
        }

        return isAdded;
    }

    public void getSpotifyDetails() {
        for (String artist : artistName) {
            System.out.println(artist);
        }
    }
}