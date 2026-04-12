class Lock {
    public String lockType; // e.g., Deadbolt, Electronic, Padlock
    public String brand;
    public boolean isSmartLock;
    public String keyCode;
    public int securityLevel; // 1 to 10

    public void displayLockInfo() {
        System.out.println("Lock Type: " + lockType);
        System.out.println("Brand: " + brand);
        System.out.println("Smart Features: " + (isSmartLock ? "Yes" : "No"));
        System.out.println("Security Rating: " + securityLevel + "/10");
    }
}