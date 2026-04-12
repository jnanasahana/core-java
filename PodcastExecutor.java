class PodcastExecutor {
    public static void main(String[] args) {
        Podcast pod = new Podcast();
        Episode ep = new Episode();
        ep.title = "The Future of AI"; 
		ep.durationMinutes = 65; 
		ep.episodeNumber = 102;
        pod.showName = "Tech Talks";
		pod.host = "Sarah Jenkins"; 
		pod.latestEp = ep;
        pod.getPodcastDetails();
    }
}