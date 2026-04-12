class ShowRoomExecutor {

    public static void main(String[] args){

        ShowRoom ref = new ShowRoom();

        boolean added = ref.addmanagerNames("Ravi");
        System.out.println(added);

        added = ref.addmanagerNames("Kiran");
        System.out.println(added);

        added = ref.addmanagerNames("Suresh");
        System.out.println(added);

        added = ref.addmanagerNames("Mahesh");
        System.out.println(added);

        added = ref.addmanagerNames("Arjun");
        System.out.println(added);

        added = ref.addmanagerNames("Vikram");
        System.out.println(added);

        added = ref.addmanagerNames("Rohit");
        System.out.println(added);

        added = ref.addmanagerNames("Ajay");
        System.out.println(added);

        added = ref.addmanagerNames("Manoj");
        System.out.println(added);

        ref.getShowRoomDetails();
    }
}