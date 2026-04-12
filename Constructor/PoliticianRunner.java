class PoliticianRunner {

    public static void main(String[] args) {

        Politician p = new Politician();
        p.politicianId = 1;
        p.politicianName = "Ravi";
        p.partyName = "ABC";

        Voter v = new Voter();
        v.voterId = 101;
        v.voterName = "Sita";

        // Object reference
        p.voter = v;

        p.getPoliticianDetails();
    }
}