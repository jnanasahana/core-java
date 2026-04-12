class PrisonRunnerOne {

    public static void main(String[] args) {

        Prison p = new Prison();
        p.prisonId = 102;
        p.prisonName = "District Jail";
        p.location = "Mysore";

        Criminal c = new Criminal();
        c.criminalId = 2;
        c.criminalName = "Kiran";

        // Using method
        p.createCriminal(c);

        p.getPrisonDetails();
    }
}