public class Door {
    public String material; // Wood, Steel, Glass
    public double height;
    public double width;
    public String color;
    public boolean isOpen;
    public Lock lock; // Association (Has-A)

    public void showDoorStatus() {
        System.out.println("--- Door Specification ---");
        System.out.println("Material: " + material);
        System.out.println("Dimensions: " + height + "ft x " + width + "ft");
        System.out.println("Color: " + color);
        System.out.println("Current State: " + (isOpen ? "Open" : "Closed"));
        if (lock != null) {
            System.out.println("--- Security System Attached ---");
            lock.displayLockInfo();
        }
        System.out.println("--------------------------");
    }
}