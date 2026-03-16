public class SmartLightExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = SmartLight.getBrand();
        System.out.println("SmartLight Brand: " + brand);

        double price = SmartLight.getPrice();
        System.out.println("SmartLight Price: " + price);

        String color = SmartLight.getColor();
        System.out.println("SmartLight Color: " + color);

        System.out.println("Main Ended");
    }
}