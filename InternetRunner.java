class InternetRunner {

    public static void main(String[] args) {

        Internet internet = new Internet();
        internet.internetId = 101;
        internet.provider = "Airtel";
        internet.speed = 100.5;

        Browser browser = new Browser();
        browser.browserId = 1;
        browser.name = "Chrome";
        browser.version = "122.0";
        browser.developer = "Google";
        browser.isSecure = true;

        internet.browser = browser;   // Linking

        internet.getInternetInfo();
    }
}