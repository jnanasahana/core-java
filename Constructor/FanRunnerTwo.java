class FanRunnerTwo {

    public static void main(String[] args) {

        Capacitor cap = new Capacitor();
        cap.capacity = 7;
        cap.brand = "Crompton";

        Fan fan = new Fan("Usha", 5, cap); // constructor

        fan.getFanDetails();
        cap.getCapacitorDetails();
    }
}