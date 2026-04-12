class PlaystoreRunner {
    public static void main(String[] args) {

        Playstore play = new Playstore();   
        play.PlaystoreId = 1;

        Application app = new Application();  

        app.applicationId = 1;
        app.version = 26.03;
        app.updatedon = "Mar 20";
        app.downloads = "10+";
        app.requiredOS = "android 5.0";
        app.Inapppurchases = 79;
        app.Offeredby = "jiostar";
        app.Releasedon = "jan 7";

        play.application = app;   
		
		play.getPlaystoreInfo();
    }
}