class Podcast {
    String showName;
    String host;
    Episode latestEp;

    public void getPodcastDetails() {
        System.out.println("Podcast: " + showName);
		System.out.println(" hosted by " + host);
        latestEp.getEpisodeDetails();
    }
}
