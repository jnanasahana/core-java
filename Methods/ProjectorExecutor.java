class ProjectorExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        String brand = Projector.getBrand();
        System.out.println("Projector Brand: " + brand);

        double price = Projector.getPrice();
        System.out.println("Projector Price: " + price);

        String color = Projector.getColor();
        System.out.println("Projector Color: " + color);

        System.out.println("Main Ended");
    }
}