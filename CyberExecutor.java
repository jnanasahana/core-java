class CyberExecutor {
    public static void main(String[] args) {
        NetworkServer mainframe = new NetworkServer();
        mainframe.ipAddress = "10.0.0.255";
        mainframe.osType = "Red Hat Enterprise";
        mainframe.activeFirewallRules = 142;

        SecurityCenter soc = new SecurityCenter();
        soc.centerName = "Global Defense Hub";
        soc.threatLevel = "Elevated (Yellow)";

        soc.targetNode = mainframe;

        soc.monitorNetwork();
        
        System.out.println("Ended");
    }
}