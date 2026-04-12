class Actor {
    public String actorName;
    public int age;
    public String nationality;
    public double height; // in feet
    public int totalMovies;

    public void displayActorInfo() {
        System.out.println("Lead Actor: " + actorName);
        System.out.println("Age: " + age);
        System.out.println("Nationality: " + nationality);
        System.out.println("Total Movies Done: " + totalMovies);
    }
}