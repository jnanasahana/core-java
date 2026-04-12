class PoliceStation {

    String[] caseNames = new String[16];
    int index;

    public boolean addcaseNames(String c) {

        boolean isAdded = false;

        if (index < caseNames.length) {

            if (c != null && !c.isEmpty()) {
                caseNames[index++] = c;
                isAdded = true;
            } else {
                System.out.println("Case is invalid");
            }

        } else {
            System.out.println("PoliceStation is full...");
        }

        return isAdded;
    }

    public void getPoliceStationDetails() {
        for (String c : caseNames) {
            System.out.println(c);
        }
    }
}