class SecurityCenter {
    String centerName;
    String threatLevel; 
    NetworkServer targetNode;

    public void monitorNetwork() {
        System.out.println("SOC: " + centerName);
        System.out.println("Current Threat Level: " + threatLevel);
        System.out.println("Accessing remote server logs...");
        
        targetNode.getServerStatus();
    }
}