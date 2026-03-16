public class DroneExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = Drone.getBrand();
        System.out.println("Drone Brand: " + brand);

        double price = Drone.getPrice();
        System.out.println("Drone Price: " + price);

        String color = Drone.getColor();
        System.out.println("Drone Color: " + color);

        System.out.println("Main Ended");
    }
}