class ACExecutor { 
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = AC.getBrand();
        System.out.println("AC Brand: " + brand);

        double price = AC.getPrice();
        System.out.println("AC Price: " + price);

        String color = AC.getColor();
        System.out.println("AC Color: " + color);

        System.out.println("Main Ended");
    }
}