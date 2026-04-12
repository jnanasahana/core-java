class Machine {
    public String machineId;
    public String machineType; // e.g., Lathe, CNC, Packaging
    public double powerConsumption; // in kW
    public String lastServiceDate;
    public boolean isAutomationEnabled;

    public void displayMachineInfo() {
        System.out.println("Machine ID: " + machineId);
        System.out.println("Type: " + machineType);
        System.out.println("Power: " + powerConsumption + " kW");
        System.out.println("Last Service: " + lastServiceDate);
        System.out.println("Auto-Mode: " + (isAutomationEnabled ? "On" : "Off"));
    }
}