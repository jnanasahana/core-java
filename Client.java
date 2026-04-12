class Client {
    public String clientName;
    public String companyName;
    public String industry;
    public String country;
    public String contactEmail;

    public void displayClientInfo() {
        System.out.println("Client Name: " + clientName);
        System.out.println("Company: " + companyName);
        System.out.println("Industry: " + industry);
        System.out.println("Location: " + country);
        System.out.println("Contact: " + contactEmail);
    }
}