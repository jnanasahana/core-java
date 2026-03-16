class LaptopExecutor {

    public static void main(String[] product) {

        System.out.println("Main Started");

        String brand = Laptop.getBrand();
        System.out.println("The Brand Name is: " + brand);

        double price = Laptop.getPrice();
        System.out.println("The Brand Price is: " + price);

        String color = Laptop.getColor();
        System.out.println("The Brand Color Name is: " + color);

        System.out.println("Main Ended");
    }
	}