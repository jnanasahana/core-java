class ShowRoom {

    String managerNames[] = new String[8];
    int index;

    public boolean addmanagerNames(String manager) {

        boolean isAdded = false;

        if (index < managerNames.length) {

            if (manager != null && !manager.isEmpty()) {
                managerNames[index++] = manager;
                isAdded = true;
            } else {
                System.out.println("Manager name is invalid");
            }

        } else {
            System.out.println("ShowRoom is full...");
        }

        return isAdded;
    }

    public void getShowRoomDetails() {
        for (String manager : managerNames) {
            System.out.println(manager);
        }
    }
}