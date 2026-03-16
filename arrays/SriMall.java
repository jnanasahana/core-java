class SriMall {

    static String shopNames[] = {
        "H&M", "Titan", "YSL", "Nykaa",
        "Burger King", "Bata", "Reliance"
    };

    public static void getShopName() {
        System.out.println("getShopName starts:\n");

        for (String shopName : shopNames) {
            System.out.println(shopName);
        }

        System.out.println("\ngetShopName ends:");
    }
}