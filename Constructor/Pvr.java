class Pvr {

    int pvrId;
    String location;
    Screen screen;

    // Default constructor
    Pvr() {
    }

    // Constructor Injection
    Pvr(int pvrId, String location, Screen screen) {
        this.pvrId = pvrId;
        this.location = location;
        this.screen = screen;
    }

    public void getPvrDetails() {
        System.out.println("PVR Id is: " + pvrId);
        System.out.println("Location is: " + location);

        // No if condition
        screen.getScreenDetails();
    }

    // Method Injection
    public boolean createScreen(Screen screen) {
        this.screen = screen;
        return true;
    }
}