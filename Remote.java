class Remote {
    public String remoteType; // e.g., Smart, Universal, IR
    public boolean hasVoiceControl;
    public int batteryLevel; // percentage
    public int totalButtons;
    public String color;

    public void displayRemoteInfo() {
        System.out.println("Remote Type: " + remoteType);
        System.out.println("Voice Control: " + (hasVoiceControl ? "Yes" : "No"));
        System.out.println("Battery: " + batteryLevel + "%");
        System.out.println("Buttons: " + totalButtons);
        System.out.println("Remote Color: " + color);
    }
}