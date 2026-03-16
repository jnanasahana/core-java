public class GameConsoleExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = GameConsole.getBrand();
        System.out.println("GameConsole Brand: " + brand);

        double price = GameConsole.getPrice();
        System.out.println("GameConsole Price: " + price);

        String color = GameConsole.getColor();
        System.out.println("GameConsole Color: " + color);

        System.out.println("Main Ended");
    }
}