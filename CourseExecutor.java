class CourseExecutor {

    public static void main(String[] args){

        Course ref = new Course();

        boolean added = ref.addtechnologyNames("Java");
        System.out.println(added);

        added = ref.addtechnologyNames("Python");
        System.out.println(added);

        added = ref.addtechnologyNames("C++");
        System.out.println(added);

        added = ref.addtechnologyNames("JavaScript");
        System.out.println(added);

        added = ref.addtechnologyNames("Spring");
        System.out.println(added);

        added = ref.addtechnologyNames("Hibernate");
        System.out.println(added);

        added = ref.addtechnologyNames("React");
        System.out.println(added);

        added = ref.addtechnologyNames("Angular");
        System.out.println(added);

        added = ref.addtechnologyNames("NodeJS");
        System.out.println(added);

        added = ref.addtechnologyNames("SQL");
        System.out.println(added);

        added = ref.addtechnologyNames("MongoDB");
        System.out.println(added);

        added = ref.addtechnologyNames("Kotlin");
        System.out.println(added);

        added = ref.addtechnologyNames("Swift");
        System.out.println(added);

        added = ref.addtechnologyNames("Go");
        System.out.println(added);

        added = ref.addtechnologyNames("Rust");
        System.out.println(added);

        added = ref.addtechnologyNames("Dart");
        System.out.println(added);

        ref.getCourseDetails();
    }
}