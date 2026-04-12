class Prison {

    int prisonId;
    String prisonName;
    String location;
    Criminal criminal;

    // Default constructor
    Prison() {
    }

    // Parameterized constructor
    Prison(int prisonId, String prisonName, String location, Criminal criminal) {
        this.prisonId = prisonId;
        this.prisonName = prisonName;
        this.location = location;
        this.criminal = criminal;
    }

    public void getPrisonDetails() {
        System.out.println("Prison Id is: " + prisonId);
        System.out.println("Prison Name is: " + prisonName);
        System.out.println("Location is: " + location);

        // No if condition (as you requested)
        criminal.getCriminalDetails();
    }

    public boolean createCriminal(Criminal criminal) {
        this.criminal = criminal;
        return true;
    }
}