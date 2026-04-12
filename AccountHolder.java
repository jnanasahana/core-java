public class AccountHolder {
    public String name;
    public long adhaarNumber; // Must be long for 12 digits
    public String address;
    public String occupation;
    public boolean isNri;

    public void getHolderDetails() {
        System.out.println("Holder Name: " + name);
        System.out.println("Adhaar: " + adhaarNumber);
        System.out.println("Address: " + address);
        System.out.println("Occupation: " + occupation);
        System.out.println("NRI Status: " + isNri);
    }
}