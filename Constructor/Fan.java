class Fan {

    String fanBrand;
    int speed;
    Capacitor capacitor;

    Fan() {
    }

    Fan(String fanBrand, int speed, Capacitor capacitor) {
        this.fanBrand = fanBrand;
        this.speed = speed;
        this.capacitor = capacitor;
    }

    public void getFanDetails() {
        System.out.println("Fan Brand: " + fanBrand);
        System.out.println("Fan Speed: " + speed);
    }

    public boolean createCapacitor(Capacitor capacitor) {
        this.capacitor = capacitor;
        return true;
    }
}