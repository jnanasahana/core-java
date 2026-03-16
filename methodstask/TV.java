class TV {

    static boolean isConnected;
    static int currentVolume;
    static int maxVolume = 7;
    static int minVolume = 0;

    static void onOrOff() {
        System.out.println("onOrOff started");

        if (isConnected == false) {
            isConnected = true;
            System.out.println("TV is turned On");
        } else {
            isConnected = false;
            System.out.println("TV is turned Off");
        }

        System.out.println("onOrOff ended");
    }

    static void increaseVolume() {
        System.out.println("increaseVolume started");

        if (isConnected == true) {
            if (currentVolume < maxVolume) {
                currentVolume = currentVolume + 1;
                System.out.println("The currentVolume is: " + currentVolume);
            } else {
                System.out.println("Maximum Volume Reached...");
            }
        } else {
            System.out.println("First Switch On the TV");
        }

        System.out.println("increaseVolume ended");
    }

    static void decreaseVolume() {
        System.out.println("decreaseVolume started");

        if (isConnected == true) {
            if (currentVolume > minVolume) {
                currentVolume = currentVolume - 1;
                System.out.println("The currentVolume is: " + currentVolume);
            } else {
                System.out.println("Minimum Volume Reached...");
            }
        } else {
            System.out.println("First Switch On the TV");
        }

        System.out.println("decreaseVolume ended");
    }
}