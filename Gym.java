class Gym {
    public String gymName;
    public String location;
    public int monthlyMembership;
    public boolean hasSteamBath;
    public int totalEquipmentCount;
    public Trainer trainer; // Association (Has-A)

    public void showGymDetails() {
        System.out.println("--- Gym Facility Details ---");
        System.out.println("Gym Name: " + gymName);
        System.out.println("Location: " + location);
        System.out.println("Monthly Fee: ₹" + monthlyMembership);
        System.out.println("Equipment Count: " + totalEquipmentCount);
        System.out.println("Steam Room: " + (hasSteamBath ? "Available" : "Not Available"));
        if (trainer != null) {
            System.out.println("--- Assigned Instructor ---");
            trainer.displayTrainerInfo();
        }
        System.out.println("----------------------------");
    }
}