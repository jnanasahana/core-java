class NetworkServer {
    String ipAddress;    
    String osType;       
    int activeFirewallRules; 

    public void getServerStatus() {
        System.out.println("IP: " + ipAddress);
        System.out.println("Operating System: " + osType);
        System.out.println("Active Security Rules: " + activeFirewallRules);
    }
}



 