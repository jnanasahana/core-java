class OrderSystemRunner {
    public static void main(String[] args) {
        System.out.println("--- Starting the Order Fulfillment Process ---");
        
        // This triggers the chain reaction through all the classes
        OrderSystem.takeOrder();
        
        System.out.println("--- Process Successfully Completed ---");
    }
}