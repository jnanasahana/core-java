class StateElection {

    String partyNames[] = new String[7];
    int index;

    public boolean addpartyNames(String p) {

        boolean isAdded = false;

        if (index < partyNames.length) {

            if (p != null && !p.isEmpty()) {
                partyNames[index++] = p;
                isAdded = true;
            } else {
                System.out.println("Party name is invalid");
            }

        } else {
            System.out.println("StateElection is full...");
        }

        return isAdded;
    }

    public void getStateElectionDetails() {
        for (String p : partyNames) {
            System.out.println(p);
        }
    }
}