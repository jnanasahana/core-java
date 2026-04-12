class Factory {
    public String factoryName;
    public String ownerName;
    public String gstNumber;
    public int totalEmployees;
    public Machine machine; // Association (Has-A)

    public void showFactoryDetails() {
        System.out.println("--- Factory Operational Data ---");
        System.out.println("Factory: " + factoryName);
        System.out.println("Owner: " + ownerName);
        System.out.println("GSTIN: " + gstNumber);
        System.out.println("Staff Size: " + totalEmployees);
        if (machine != null) {
            System.out.println("--- Machine Monitoring ---");
            machine.displayMachineInfo();
        }
        System.out.println("--------------------------------");
    }
}