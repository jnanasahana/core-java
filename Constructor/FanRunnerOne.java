class FanRunnerOne {

    public static void main(String[] args) {

        Fan fan = new Fan();
        fan.fanBrand = "Orient";
        fan.speed = 4;

        Capacitor cap = new Capacitor();
        cap.capacity = 6;
        cap.brand = "Havells";

        fan.createCapacitor(cap); // using method

        fan.getFanDetails();
        cap.getCapacitorDetails();
    }
}