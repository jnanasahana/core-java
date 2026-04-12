class PrisonRunner {

    public static void main(String[] args) {

        Prison p = new Prison();
        p.prisonId = 101;
        p.prisonName = "Central Jail";
        p.location = "Bangalore";

        Criminal c = new Criminal();
        c.criminalId = 1;
        c.criminalName = "Ravi";

        // Direct object reference
        p.criminal = c;

        p.getPrisonDetails();
    }
}