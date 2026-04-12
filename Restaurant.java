class Restaurant {
    public String restaurantName;
    public String cuisineType;
    public int seatingCapacity;
    public double averageRating;
    public boolean servesAlcohol;
    public Chef chef; // Association (Has-A)

    public void showRestaurantDetails() {
        System.out.println("--- Restaurant Overview ---");
        System.out.println("Name: " + restaurantName);
        System.out.println("Cuisine: " + cuisineType);
        System.out.println("Capacity: " + seatingCapacity + " seats");
        System.out.println("Rating: " + averageRating + " stars");
        System.out.println("Bar: " + (servesAlcohol ? "Yes" : "No"));
        if (chef != null) {
            System.out.println("--- Kitchen Management ---");
            chef.displayChefInfo();
        }
        System.out.println("---------------------------");
    }
}