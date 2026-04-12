class Fan {
    int fanId;
    String brand;
    String color;
    int speed;
    Capacitor capacitor;

    void getFanDetails() {
        System.out.println("Fan Id: " + fanId);
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Speed: " + speed);
        capacitor.getCapacitorDetails();
    }
}