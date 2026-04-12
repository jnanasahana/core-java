class Trainer {
    public String trainerName;
    public String certification; // e.g., ACE, NASM, Gold's Gym
    public int experienceYears;
    public String specialization; // e.g., Weight Loss, Bodybuilding, Yoga
    public double personalTrainingFee;

    public void displayTrainerInfo() {
        System.out.println("Trainer: " + trainerName);
        System.out.println("Certification: " + certification);
        System.out.println("Experience: " + experienceYears + " Years");
        System.out.println("Specialization: " + specialization);
        System.out.println("PT Monthly Fee: ₹" + personalTrainingFee);
    }
}