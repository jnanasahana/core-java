class PodCast {
    public String showTitle;
    public String hostName;
    public int episodeNumber;
    public double durationMinutes;
    public String platform; // e.g., Spotify, Apple Podcasts, YouTube
    public Guest guest; // Association (Has-A)

    public void showEpisodeDetails() {
        System.out.println("--- Podcast Episode Summary ---");
        System.out.println("Show: " + showTitle);
        System.out.println("Host: " + hostName);
        System.out.println("Episode: #" + episodeNumber);
        System.out.println("Duration: " + durationMinutes + " mins");
        System.out.println("Streaming on: " + platform);
        if (guest != null) {
            System.out.println("--- Featured Guest ---");
            guest.displayGuestInfo();
        }
        System.out.println("--------------------------------");
    }
}