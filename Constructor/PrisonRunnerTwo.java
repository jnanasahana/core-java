class PrisonRunnerTwo {

    public static void main(String[] args) {

        Criminal c = new Criminal();
        c.criminalId = 3;
        c.criminalName = "Arjun";

        // Using constructor
        Prison p = new Prison(103, "High Security Jail", "Delhi", c);

        p.getPrisonDetails();
    }
}