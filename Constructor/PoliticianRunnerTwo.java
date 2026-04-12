class PoliticianRunnerTwo {

    public static void main(String[] args) {

        Voter v = new Voter();
        v.voterId = 103;
        v.voterName = "Anu";

        // Constructor injection
        Politician p = new Politician(3, "Suresh", "DEF", v);

        p.getPoliticianDetails();
    }
}