public class CountryRunner {
    public static void main(String[] args) {
        System.out.println("--- INITIATING FISCAL YEAR FLOW ---");
        
        // Data Invocation: Passing the initial fund value
        double initialNationalFunds = 1000000.00; 
        Country.run(initialNationalFunds);
        
        System.out.println("--- FLOW COMPLETED ---");
    }
}