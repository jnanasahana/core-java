class OttPlatform {
    public String platformName;
    public String ownerCompany;
    public int totalContentCount;
    public double playStoreRating;
    public boolean hasOriginals;
    public Subscription subscription; // Association (Has-A)

    public void showPlatformDetails() {
        System.out.println("--- OTT Platform Details ---");
        System.out.println("Platform: " + platformName);
        System.out.println("Owned by: " + ownerCompany);
        System.out.println("Content Library: " + totalContentCount + "+ titles");
        System.out.println("Rating: " + playStoreRating + "/5");
        System.out.println("Original Series: " + (hasOriginals ? "Available" : "Not Available"));
        if (subscription != null) {
            System.out.println("--- Active Subscription Plan ---");
            subscription.displaySubscriptionInfo();
        }
        System.out.println("----------------------------");
    }
}