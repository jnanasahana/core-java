class Internet {

    int internetId;
    String provider;
    double speed;

    Browser browser;   // HAS-A relationship

    public void getInternetInfo() {

        System.out.println("Internet details are...");
        System.out.println("Internet Id: " + internetId);
        System.out.println("Provider: " + provider);
        System.out.println("Speed: " + speed + " Mbps");

        browser.getBrowserInfo();
    }
}