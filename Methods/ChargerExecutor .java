public class ChargerExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = Charger.getBrand();
        System.out.println("Charger Brand: " + brand);

        double price = Charger.getPrice();
        System.out.println("Charger Price: " + price);

        String color = Charger.getColor();
        System.out.println("Charger Color: " + color);

        System.out.println("Main Ended");
    }
}