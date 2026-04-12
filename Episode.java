class Episode {
    public int episodeNumber;
    public String title;
    public double durationMinutes;
    public String releaseDate;
    public double viewershipMillions;

    public void displayEpisodeInfo() {
        System.out.println("Ep #" + episodeNumber + ": " + title);
        System.out.println("Duration: " + durationMinutes + " mins");
        System.out.println("Released: " + releaseDate);
        System.out.println("Viewers: " + viewershipMillions + "M");
    }
}