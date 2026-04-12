class YouTubeExecutor {

    public static void main(String[] args){

        YouTube ref = new YouTube();

        boolean added = ref.addvideoTitleNames("Java Tutorial");
        System.out.println(added);

        added = ref.addvideoTitleNames("Spring Boot");
        System.out.println(added);

        added = ref.addvideoTitleNames("React JS");
        System.out.println(added);

        added = ref.addvideoTitleNames("Angular Basics");
        System.out.println(added);

        added = ref.addvideoTitleNames("Python for Beginners");
        System.out.println(added);

        added = ref.addvideoTitleNames("Data Structures");
        System.out.println(added);

        added = ref.addvideoTitleNames("Algorithms");
        System.out.println(added);

        added = ref.addvideoTitleNames("Kotlin Android");
        System.out.println(added);

        added = ref.addvideoTitleNames("Flutter App");
        System.out.println(added);

        added = ref.addvideoTitleNames("Machine Learning");
        System.out.println(added);

        added = ref.addvideoTitleNames("AI Basics");
        System.out.println(added);

        added = ref.addvideoTitleNames("Cyber Security");
        System.out.println(added);

        added = ref.addvideoTitleNames("Cloud Computing");
        System.out.println(added);

        added = ref.addvideoTitleNames("DevOps");
        System.out.println(added);

        added = ref.addvideoTitleNames("System Design");
        System.out.println(added);

        ref.getYouTubeDetails();
    }
}