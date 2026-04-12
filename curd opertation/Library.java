class Library {

    String[] bookNames = new String[13];
    int index;

    public boolean addbookNames(String book) {

        boolean isAdded = false;

        if (index < bookNames.length) {

            if (book != null && !book.isEmpty()) {
                bookNames[index++] = book;
                isAdded = true;
            } else {
                System.out.println("Book is invalid");
            }

        } else {
            System.out.println("Library is full...");
        }

        return isAdded;
    }

    public void getLibraryDetails() {
        for (String book : bookNames) {
            System.out.println(book);
        }
    }
}