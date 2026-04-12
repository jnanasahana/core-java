class StateElectionExecutor {

    public static void main(String[] args){

        StateElection ref = new StateElection();

        boolean added = ref.addpartyNames("BJP");
        System.out.println(added);

        added = ref.addpartyNames("Congress");
        System.out.println(added);

        added = ref.addpartyNames("JDS");
        System.out.println(added);

        added = ref.addpartyNames("AAP");
        System.out.println(added);

        added = ref.addpartyNames("TDP");
        System.out.println(added);

        added = ref.addpartyNames("DMK");
        System.out.println(added);

        added = ref.addpartyNames("Shiv Sena");
        System.out.println(added);

        // Extra (will fail because size = 7)
        added = ref.addpartyNames("TRS");
        System.out.println(added);

        ref.getStateElectionDetails();
    }
}