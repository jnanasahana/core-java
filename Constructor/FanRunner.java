class FanRunner {

    public static void main(String[] args) {

        Fan fan = new Fan();
        fan.fanBrand = "Usha";
        fan.speed = 3;

        Capacitor cap = new Capacitor();
        cap.capacity = 5;
        cap.brand = "Bajaj";

        fan.capacitor = cap; // direct reference

        fan.getFanDetails();
        cap.getCapacitorDetails();
    }
}