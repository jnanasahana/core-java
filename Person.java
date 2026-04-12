class Person {
    public String name;
    public int age;
    public String gender;
    public String bloodGroup;
    public String city;
    public GovernmentIdentification idCard; // Association (Has-A)

    public void showPersonDetails() {
        System.out.println("--- Personal Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Resident City: " + city);
        if (idCard != null) {
            System.out.println("--- Identification Info ---");
            idCard.displayIdDetails();
        }
        System.out.println("-------------------------");
    }
}