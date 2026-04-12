class Movies {

    String[] casts = new String[9];
    int index;

    public boolean addcasts(String cast) {

        boolean isAdded = false;

        if (index < casts.length) {

            if (cast != null && !cast.isEmpty()) {
                casts[index++] = cast;
                isAdded = true;
            } else {
                System.out.println("Cast is invalid");
            }

        } else {
            System.out.println("Movie is full...");
        }

        return isAdded;
    }

    public void getMoviesDetails() {
        for (String cast : casts) {
            System.out.println(cast);
        }
    }
}