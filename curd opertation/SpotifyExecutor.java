class SpotifyExecutor {

    public static void main(String[] args){

        Spotify ref = new Spotify();

        boolean added = ref.addartistName("Arijit Singh");
        System.out.println(added);

        added = ref.addartistName("Sonu Nigam");
        System.out.println(added);

        added = ref.addartistName("Shreya Ghoshal");
        System.out.println(added);

        added = ref.addartistName("Armaan Malik");
        System.out.println(added);

        added = ref.addartistName("Neha Kakkar");
        System.out.println(added);

        added = ref.addartistName("KK");
        System.out.println(added);

        added = ref.addartistName("Atif Aslam");
        System.out.println(added);

        added = ref.addartistName("Sid Sriram");
        System.out.println(added);

        added = ref.addartistName("Jubin Nautiyal");
        System.out.println(added);

        added = ref.addartistName("Anirudh");
        System.out.println(added);

        added = ref.addartistName("Yuvan Shankar Raja");
        System.out.println(added);

        ref.getSpotifyDetails();
    }
}