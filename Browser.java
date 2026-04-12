class Browser {

    int browserId;
    String name;
    String version;
    String developer;
    boolean isSecure;

    public void getBrowserInfo() {

        System.out.println("Browser details are...");
        System.out.println("Browser Id: " + browserId);
        System.out.println("Name: " + name);
        System.out.println("Version: " + version);
        System.out.println("Developer: " + developer);
        System.out.println("Secure: " + isSecure);
    }
}