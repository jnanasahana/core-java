class Mortuary {

    int mortuaryId;
    String location;
    String type;
    DeadBody deadBody;

    // Default constructor
    Mortuary() {
    }

    // Parameterized constructor
    Mortuary(int mortuaryId, String location, String type, DeadBody deadBody) {
        this.mortuaryId = mortuaryId;
        this.location = location;
        this.type = type;
        this.deadBody = deadBody;
    }

    public void getMortuaryDetails() {
        System.out.println("Mortuary Id: " + mortuaryId);
        System.out.println("Location: " + location);
        System.out.println("Type: " + type);

        // No if condition
        deadBody.getDeadBodyDetails();
    }

    // Method injection
    public boolean createDeadBody(DeadBody deadBody) {
        this.deadBody = deadBody;
        return true;
    }
}