class PvrRunnerOne {

    public static void main(String[] args) {

        Pvr p = new Pvr();
        p.pvrId = 2;
        p.location = "Mysore";

        Screen s = new Screen();
        s.screenId = 102;
        s.screenType = "3D";

        // Method
        p.createScreen(s);

        p.getPvrDetails();
    }
}