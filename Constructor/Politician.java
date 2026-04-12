class Politician {

    int politicianId;
    String politicianName;
    String partyName;
    Voter voter;

    // Default constructor
    Politician() {
    }

    // Constructor Injection
    Politician(int politicianId, String politicianName, String partyName, Voter voter) {
        this.politicianId = politicianId;
        this.politicianName = politicianName;
        this.partyName = partyName;
        this.voter = voter;
    }

    public void getPoliticianDetails() {
        System.out.println("Politician Id is: " + politicianId);
        System.out.println("Politician Name is: " + politicianName);
        System.out.println("Party Name is: " + partyName);

        voter.getVoterDetails(); // no if condition
    }

    // Method Injection
    public boolean createVoter(Voter voter) {
        this.voter = voter;
        return true;
    }
}