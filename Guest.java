class Guest {
    public String guestName;
    public String occupation; // e.g., Entrepreneur, Author, Scientist
    public String socialMediaHandle;
    public int followersCount;
    public String topicOfExpertise;

    public void displayGuestInfo() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Occupation: " + occupation);
        System.out.println("Topic: " + topicOfExpertise);
        System.out.println("Social: " + socialMediaHandle);
        System.out.println("Reach: " + followersCount + " followers");
    }
}