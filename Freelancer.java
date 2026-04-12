class Freelancer {
    public String freelancerName;
    public String skillSet;
    public double hourlyRate;
    public int projectsCompleted;
    public boolean isAvailable;
    public Client client; // Association (Has-A)

    public void showFreelancerDetails() {
        System.out.println("--- Freelancer Portfolio ---");
        System.out.println("Freelancer: " + freelancerName);
        System.out.println("Skills: " + skillSet);
        System.out.println("Rate: $" + hourlyRate + "/hr");
        System.out.println("Experience: " + projectsCompleted + " projects");
        System.out.println("Status: " + (isAvailable ? "Available" : "Busy"));
        if (client != null) {
            System.out.println("--- Current Active Client ---");
            client.displayClientInfo();
        }
        System.out.println("----------------------------");
    }
}