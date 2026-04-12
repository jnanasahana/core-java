class MoviesExecutor {

    public static void main(String[] args){

        Movies ref = new Movies();

        boolean added = ref.addcasts("Puneeth");
        System.out.println(added);

        added = ref.addcasts("Yash");
        System.out.println(added);

        added = ref.addcasts("Sudeep");
        System.out.println(added);

        added = ref.addcasts("Rishab");
        System.out.println(added);

        added = ref.addcasts("Vishnuvaradhan");
        System.out.println(added);

        added = ref.addcasts("Rakshith");
        System.out.println(added);

        added = ref.addcasts("Upendra");
        System.out.println(added);

        added = ref.addcasts("Ganesh");
        System.out.println(added);

        added = ref.addcasts("Ramesh");
        System.out.println(added);

        ref.getMoviesDetails();
    }
}