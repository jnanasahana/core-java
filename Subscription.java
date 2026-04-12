class Subscription {
    public String planName; // e.g., Basic, Gold, Premium
    public double price;
    public int validityDays;
    public String resolution; // e.g., 1080p, 4K
    public boolean allowsOfflineDownload;

    public void displaySubscriptionInfo() {
        System.out.println("Plan: " + planName);
        System.out.println("Price: ₹" + price);
        System.out.println("Validity: " + validityDays + " days");
        System.out.println("Max Resolution: " + resolution);
        System.out.println("Offline Access: " + (allowsOfflineDownload ? "Yes" : "No"));
    }
}