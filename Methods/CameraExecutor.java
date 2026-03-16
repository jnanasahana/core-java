class CameraExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Call Camera methods
        String brand = Camera.getBrand();
        System.out.println("Camera Brand: " + brand);

        double price = Camera.getPrice();
        System.out.println("Camera Price: " + price);

        String color = Camera.getColor();
        System.out.println("Camera Color: " + color);

        System.out.println("Main Ended");
    }
}