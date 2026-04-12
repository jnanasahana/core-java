class PvrRunnerTwo {

    public static void main(String[] args) {

        Screen s = new Screen();
        s.screenId = 103;
        s.screenType = "4DX";

        // Constructor
        Pvr p = new Pvr(3, "Hyderabad", s);

        p.getPvrDetails();
    }
}