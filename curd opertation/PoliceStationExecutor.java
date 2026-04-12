class PoliceStationExecutor {

    public static void main(String[] args) {

        PoliceStation ref = new PoliceStation();

        boolean added = ref.addcaseNames("Theft");
        System.out.println(added);

        added = ref.addcaseNames("Robbery");
        System.out.println(added);

        added = ref.addcaseNames("Fraud");
        System.out.println(added);

        added = ref.addcaseNames("Murder");
        System.out.println(added);

        added = ref.addcaseNames("Cyber Crime");
        System.out.println(added);

        added = ref.addcaseNames("Kidnapping");
        System.out.println(added);

        added = ref.addcaseNames("Assault");
        System.out.println(added);

        added = ref.addcaseNames("Burglary");
        System.out.println(added);

        added = ref.addcaseNames("Drug Trafficking");
        System.out.println(added);

        added = ref.addcaseNames("Money Laundering");
        System.out.println(added);

        added = ref.addcaseNames("Extortion");
        System.out.println(added);

        added = ref.addcaseNames("Vandalism");
        System.out.println(added);

        added = ref.addcaseNames("Domestic Violence");
        System.out.println(added);

        added = ref.addcaseNames("Smuggling");
        System.out.println(added);

        added = ref.addcaseNames("Terrorism");
        System.out.println(added);

        added = ref.addcaseNames("Bribery");
        System.out.println(added);

        // extra (will fail - array full)
        added = ref.addcaseNames("Illegal Gambling");
        System.out.println(added);

        ref.getPoliceStationDetails();
    }
}