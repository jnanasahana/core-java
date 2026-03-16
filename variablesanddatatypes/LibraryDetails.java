class LibraryDetails {

    // ----- Static Variables -----
    static String bookTitle = "Wings of Fire";
    static String authorName = "A.P.J Abdul Kalam";
    static String genre = "Autobiography";
    static double bookPrice = 299.0;
    static int authorAge = 83;
    static String publisher = "Universities Press";
    static int publicationYear = 1999;
    static String language = "English";
    static int totalPages = 180;
    static String isbn = "9788173711466";
    static String libraryName = "City Central Library";
    static String shelfNumber = "A12";
    static int edition = 1;
    static double rating = 4.8;
    static boolean availability = true;

    public static void main(String[] args) {

        // ----- Local Variables -----
        String bookTitle_local = "Wings of Fire";
        String authorName_local = "A.P.J Abdul Kalam";
        String genre_local = "Autobiography";
        double bookPrice_local = 299.0;
        int authorAge_local = 83;
        String publisher_local = "Universities Press";
        int publicationYear_local = 1999;
        String language_local = "English";
        int totalPages_local = 180;
        String isbn_local = "9788173711466";
        String libraryName_local = "City Central Library";
        String shelfNumber_local = "A12";
        int edition_local = 1;
        double rating_local = 4.8;
        boolean availability_local = true;

        // ----- Printing Local Variables -----
        System.out.println("Book Details (Local Variables):");
        System.out.println("Title: " + bookTitle_local);
        System.out.println("Author: " + authorName_local);
        System.out.println("Genre: " + genre_local);
        System.out.println("Price: " + bookPrice_local);
        System.out.println("Author Age: " + authorAge_local);
        System.out.println("Publisher: " + publisher_local);
        System.out.println("Publication Year: " + publicationYear_local);
        System.out.println("Language: " + language_local);
        System.out.println("Total Pages: " + totalPages_local);
        System.out.println("ISBN: " + isbn_local);
        System.out.println("Library Name: " + libraryName_local);
        System.out.println("Shelf Number: " + shelfNumber_local);
        System.out.println("Edition: " + edition_local);
        System.out.println("Rating: " + rating_local);
        System.out.println("Availability: " + availability_local);

        System.out.println();

        // ----- Printing Static Variables -----
        System.out.println("Book Details (Static Variables):");
        System.out.println("Title: " + LibraryDetails.bookTitle);
        System.out.println("Author: " + LibraryDetails.authorName);
        System.out.println("Genre: " + LibraryDetails.genre);
        System.out.println("Price: " + LibraryDetails.bookPrice);
        System.out.println("Author Age: " + LibraryDetails.authorAge);
        System.out.println("Publisher: " + LibraryDetails.publisher);
        System.out.println("Publication Year: " + LibraryDetails.publicationYear);
        System.out.println("Language: " + LibraryDetails.language);
        System.out.println("Total Pages: " + LibraryDetails.totalPages);
        System.out.println("ISBN: " + LibraryDetails.isbn);
        System.out.println("Library Name: " + LibraryDetails.libraryName);
        System.out.println("Shelf Number: " + LibraryDetails.shelfNumber);
        System.out.println("Edition: " + LibraryDetails.edition);
        System.out.println("Rating: " + LibraryDetails.rating);
        System.out.println("Availability: " + LibraryDetails.availability);
    }
}
