public class CustomerRunner {
    public static void main(String[] args) {
        System.out.println("Main started: Initiating Address Retrieval...");
        
        // Calling the first method in the chain
        Customer.address();
        
        System.out.println("Main ended: Data retrieval complete.");
    }
}