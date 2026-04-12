class Amazon {

    String categoryNames[] = new String[21];
    int index;

    public boolean addcategoryNames(String category) {

        boolean isAdded = false;

        if (index < categoryNames.length) {

            if (category != null && !category.isEmpty()) {
                categoryNames[index++] = category;
                isAdded = true;
            } else {
                System.out.println("Category is invalid");
            }

        } else {
            System.out.println("Amazon is full...");
        }

        return isAdded;
    }

    public void getAmazonDetails() {
        for (String category : categoryNames) {
            System.out.println(category);
        }
    }
}