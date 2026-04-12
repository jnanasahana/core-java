class PoliticianRunnerOne {

    public static void main(String[] args) {

        Politician p = new Politician();
        p.politicianId = 2;
        p.politicianName = "Kiran";
        p.partyName = "XYZ";

        Voter v = new Voter();
        v.voterId = 102;
        v.voterName = "Ramesh";

        // Method injection
        p.createVoter(v);

        p.getPoliticianDetails();
    }
}