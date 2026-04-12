public class GovernmentIdentification {
    public String idType; // e.g., Aadhar, PAN, VoterID
    public String idNumber;
    public String issuedDate;
    public String expiryDate;
    public String issuingAuthority; // e.g., UIDAI, Income Tax Dept

    public void displayIdDetails() {
        System.out.println("ID Type: " + idType);
        System.out.println("ID Number: " + idNumber);
        System.out.println("Issued On: " + issuedDate);
        System.out.println("Expires On: " + (expiryDate != null ? expiryDate : "N/A"));
        System.out.println("Authority: " + issuingAuthority);
    }
}