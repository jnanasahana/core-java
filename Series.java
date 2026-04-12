class Series {
    public String seriesName;
    public String director;
    public int totalSeasons;
    public double imdbRating;
    public Episode episode; // Association (Has-A)

    public void showSeriesDetails() {
        System.out.println("--- Series Information ---");
        System.out.println("Series: " + seriesName);
        System.out.println("Director: " + director);
        System.out.println("Seasons: " + totalSeasons);
        System.out.println("IMDb: " + imdbRating);
        if (episode != null) {
            System.out.println("--- Featured Episode ---");
            episode.displayEpisodeInfo();
        }
        System.out.println("--------------------------");
    }
}