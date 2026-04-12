class Chef {
    public String chefName;
    public String specialization; // e.g., Italian, Continental, South Indian
    public int yearsOfExperience;
    public String qualification; // e.g., Culinary Arts Degree
    public double annualSalary;

    public void displayChefInfo() {
        System.out.println("Head Chef: " + chefName);
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + yearsOfExperience + " Years");
        System.out.println("Qualification: " + qualification);
        System.out.println("Salary: ₹" + annualSalary);
    }
}