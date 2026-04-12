class Capacitor {

    int capacitorId;   
    String brand;
    String type;
    int voltage;
    boolean working;

    public void getCapacitorDetails() {
        System.out.println("Capacitor Id: " + capacitorId);
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Voltage: " + voltage);
        System.out.println("Working: " + working);
    }
}