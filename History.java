public class History {
    public String transactionId;
    public String receiverName;
    public double amount;
    public String status; // Success, Pending, Failed
    public String date;

    public void showTransaction() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("To: " + receiverName);
        System.out.println("Amount: ₹" + amount);
        System.out.println("Status: " + status);
        System.out.println("Date: " + date);
    }
}