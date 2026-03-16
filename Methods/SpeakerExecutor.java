class SpeakerExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Call Speaker methods correctly
        String brand = Speaker.getBrand();
        System.out.println("Speaker Brand: " + brand);

        double price = Speaker.getPrice();
        System.out.println("Speaker Price: " + price);

        String color = Speaker.getColor();
        System.out.println("Speaker Color: " + color);

        System.out.println("Main Ended");
    }
}