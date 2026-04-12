class AmazonExecutor {

    public static void main(String[] args) {

        Amazon ref = new Amazon();

        boolean added;

        added = ref.addcategoryNames("Electronics");
        System.out.println(added);

        added = ref.addcategoryNames("Mobiles");
        System.out.println(added);

        added = ref.addcategoryNames("Laptops");
        System.out.println(added);

        added = ref.addcategoryNames("Fashion");
        System.out.println(added);

        added = ref.addcategoryNames("Men Clothing");
        System.out.println(added);

        added = ref.addcategoryNames("Women Clothing");
        System.out.println(added);

        added = ref.addcategoryNames("Kids Wear");
        System.out.println(added);

        added = ref.addcategoryNames("Home Appliances");
        System.out.println(added);

        added = ref.addcategoryNames("Kitchen Items");
        System.out.println(added);

        added = ref.addcategoryNames("Furniture");
        System.out.println(added);

        added = ref.addcategoryNames("Books");
        System.out.println(added);

        added = ref.addcategoryNames("Toys");
        System.out.println(added);

        added = ref.addcategoryNames("Sports");
        System.out.println(added);

        added = ref.addcategoryNames("Fitness");
        System.out.println(added);

        added = ref.addcategoryNames("Beauty");
        System.out.println(added);

        added = ref.addcategoryNames("Groceries");
        System.out.println(added);

        added = ref.addcategoryNames("Pet Supplies");
        System.out.println(added);

        added = ref.addcategoryNames("Automotive");
        System.out.println(added);

        added = ref.addcategoryNames("Garden");
        System.out.println(added);

        added = ref.addcategoryNames("Office Supplies");
        System.out.println(added);

        added = ref.addcategoryNames("Music Instruments");
        System.out.println(added);

        ref.getAmazonDetails();
    }
}