class WashingMachineExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Correctly call WashingMachine methods
        String brand = WashingMachine.getBrand();
        System.out.println("WashingMachine Brand: " + brand);

        double price = WashingMachine.getPrice();
        System.out.println("WashingMachine Price: " + price);

        String color = WashingMachine.getColor();
        System.out.println("WashingMachine Color: " + color);

        System.out.println("Main Ended");
    }
}