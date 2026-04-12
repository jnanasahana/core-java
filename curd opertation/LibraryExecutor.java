class LibraryExecutor {

    public static void main(String[] args){

        Library ref = new Library();

        boolean added = ref.addbookNames("Java");
        System.out.println(added);

        added = ref.addbookNames("Python");
        System.out.println(added);

        added = ref.addbookNames("C Programming");
        System.out.println(added);

        added = ref.addbookNames("Data Structures");
        System.out.println(added);

        added = ref.addbookNames("Algorithms");
        System.out.println(added);

        added = ref.addbookNames("Operating System");
        System.out.println(added);

        added = ref.addbookNames("DBMS");
        System.out.println(added);

        added = ref.addbookNames("Computer Networks");
        System.out.println(added);

        added = ref.addbookNames("Spring Boot");
        System.out.println(added);

        added = ref.addbookNames("Hibernate");
        System.out.println(added);

        added = ref.addbookNames("Microservices");
        System.out.println(added);

        added = ref.addbookNames("Cloud Computing");
        System.out.println(added);

        added = ref.addbookNames("AI");
        System.out.println(added);

        // Extra (will fail - array full)
        added = ref.addbookNames("Machine Learning");
        System.out.println(added);

        ref.getLibraryDetails();
    }
}