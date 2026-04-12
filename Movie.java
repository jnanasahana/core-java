class Movie {
    public String movieName;
    public String director;
    public String genre;
    public double budget; // in Crores
    public double rating;
    public Actor actor; // Association (Has-A)

    public void showMovieDetails() {
        System.out.println("--- Movie Production Details ---");
        System.out.println("Movie: " + movieName);
        System.out.println("Director: " + director);
        System.out.println("Genre: " + genre);
        System.out.println("Rating: " + rating + "/10");
        if (actor != null) {
            System.out.println("--- Casting Info ---");
            actor.displayActorInfo();
        }
        System.out.println("--------------------------------");
    }
}