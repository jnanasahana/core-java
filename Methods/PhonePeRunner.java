class PhonePeRunner {

    public static void main(String[] args) {

        double premium = PhonePe.searchInsurancePremium("Hdfc Ergo");
        System.out.println("\nPremium: " + premium);

        premium = PhonePe.searchInsurancePremium("Star Health");
        System.out.println("\nPremium: " + premium);

        premium = PhonePe.searchInsurancePremium("Icic Lombard");
        System.out.println("\nPremium: " + premium);

        premium = PhonePe.searchInsurancePremium("Aqua");
        System.out.println("\nPremium: " + premium);

        premium = PhonePe.searchInsurancePremium("Jeevan Saathi");
        System.out.println("\nPremium: " + premium);
    }
}