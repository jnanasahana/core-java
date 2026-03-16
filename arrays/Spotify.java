class Spotify {

    static String songsNames[] = {
        "Naane Bhagyavathi", "Jotheyage Hithavagi","Jothe Jotheyali",
        "Rutho Jo Tum", "Adey Bhoomi Adey Bhanu"
    };

    public static void getSongNames() {

        System.out.println("The Spotify Songs:\n");

        for(String song : songsNames) {
            System.out.println(song);  
        }
    }
}