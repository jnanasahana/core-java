class MobileExecutor {

    public static void main(String[] product) {

        System.out.println("Main Started");

        String brand = Mobile.getBrand();
        System.out.println("The Brand Name is: " + brand);

        double price = Mobile.getPrice();
        System.out.println("The Brand Price is: " + price);

        String color = Mobile.getColor();
        System.out.println("The Brand Color Name is: " + color);

        System.out.println("Main Ended");
    }
}