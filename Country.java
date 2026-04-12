class Country {

    String states[] = new String[29];
    int index;

    // create operation
    public boolean addstates(String state) {

        boolean isStatesAdd = false;

        if (index < states.length) {

            if (state != null && !state.isEmpty()) {
                states[index++] = state;
                isStatesAdd = true;
            } else {
                System.out.println("State name is invalid");
            }

        } else {
            System.out.println("Country is full length, contact us...");
        }

        return isStatesAdd;
    }

    public void getCountryDetails() {
        for (String state : states) {
                System.out.println(state);
        }
    }
}