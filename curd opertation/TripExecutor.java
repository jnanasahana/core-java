class TripExecutor {

    public static void main(String[] args) {

        Trip ref = new Trip();

        boolean added = ref.addplaces("Goa");
        System.out.println(added);

        added = ref.addplaces("Ooty");
        System.out.println(added);

        added = ref.addplaces("Coorg");
        System.out.println(added);

        added = ref.addplaces("Mysore");
        System.out.println(added);

        added = ref.addplaces("Kerala");
        System.out.println(added);

        added = ref.addplaces("Manali");
        System.out.println(added);

        added = ref.addplaces("Shimla");
        System.out.println(added);

        added = ref.addplaces("Delhi");
        System.out.println(added);

        added = ref.addplaces("Mumbai");
        System.out.println(added);

        added = ref.addplaces("Chennai");
        System.out.println(added);

        added = ref.addplaces("Hyderabad");
        System.out.println(added);

        added = ref.addplaces("Pune");
        System.out.println(added);

        added = ref.addplaces("Jaipur");
        System.out.println(added);

        added = ref.addplaces("Agra");
        System.out.println(added);

        ref.getTripDetails();
    }
}