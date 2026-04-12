class Platform {
    public int platformNumber;
    public String platformType; // e.g., Main, Loop, Terminal
    public boolean hasEscalator;
    public String currentTrainName;
    public String arrivalTime;

    public void displayPlatformInfo() {
        System.out.println("Platform No: " + platformNumber);
        System.out.println("Type: " + platformType);
        System.out.println("Escalator Available: " + hasEscalator);
        System.out.println("Current Train: " + currentTrainName);
        System.out.println("Scheduled Arrival: " + arrivalTime);
    }
}