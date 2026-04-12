class SuperMarket {

    String[] productNames = new String[8];
    int index;

    public boolean addproductNames(String product) {

        boolean isAdded = false;

        if (index < productNames.length) {

            if (product != null && !product.isEmpty()) {
                productNames[index++] = product;
                isAdded = true;
            } else {
                System.out.println("Product is invalid");
            }

        } else {
            System.out.println("SuperMarket is full...");
        }

        return isAdded;
    }

    public void getSuperMarketDetails() {
        for (String product : productNames) {
            System.out.println(product);
        }
    }
}