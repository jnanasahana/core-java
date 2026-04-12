class PvrRunner {

    public static void main(String[] args) {

        Pvr p = new Pvr();
        p.pvrId = 1;
        p.location = "Bangalore";

        Screen s = new Screen();
        s.screenId = 101;
        s.screenType = "IMAX";

        // Object reference
        p.screen = s;

        p.getPvrDetails();
    }
}