class VehicleDetails {

    // ----- Car Static Variables -----
	static String carName = "Swift";
    static String carBrand = "Maruti";
    static String carColor = "Red";
    static int carPrice = 800000;
    static String fuelType = "Petrol";
    static int seatingCapacity = 5;
    static double mileage = 22.5;
    static String transmissionType = "Manual";
    static String engineType = "1.2L";
    static int modelYear = 2023;
    static String registrationNumber = "KA01AB1234";
    static String ownerName = "Rahul";
    static String insuranceType = "Full Coverage";
    static double roadTax = 50000.0;
    static String manufacturerCountry = "India";	

    public static void main(String[] args) {

        // ----- Car Local Variables -----
        String carName_local = "Swift";
        String carBrand_local = "Maruti";
        String carColor_local = "Red";
        int carPrice_local = 800000;
        String fuelType_local = "Petrol";
        int seatingCapacity_local = 5;
        double mileage_local = 22.5;
        String transmissionType_local = "Manual";
        String engineType_local = "1.2L";
        int modelYear_local = 2023;
        String registrationNumber_local = "KA01AB1234";
        String ownerName_local = "Rahul";
        String insuranceType_local = "Full Coverage";
        double roadTax_local = 50000.0;
        String manufacturerCountry_local = "India";

        // ----- Printing Local Values -----
        System.out.println("Car Details (Local Variables):");
        System.out.println("Car Name: " + carName_local);
        System.out.println("Brand: " + carBrand_local);
        System.out.println("Color: " + carColor_local);
        System.out.println("Price: " + carPrice_local);
        System.out.println("Fuel Type: " + fuelType_local);
        System.out.println("Seating Capacity: " + seatingCapacity_local);
        System.out.println("Mileage: " + mileage_local);
        System.out.println("Transmission: " + transmissionType_local);
        System.out.println("Engine Type: " + engineType_local);
        System.out.println("Model Year: " + modelYear_local);
        System.out.println("Registration No: " + registrationNumber_local);
        System.out.println("Owner Name: " + ownerName_local);
        System.out.println("Insurance Type: " + insuranceType_local);
        System.out.println("Road Tax: " + roadTax_local);
        System.out.println("Manufacturer Country: " + manufacturerCountry_local);

        System.out.println();

        // ----- Printing Static Values -----
        System.out.println("Car Details (Static Variables):");
        System.out.println("Car Name: " + VehicleDetails.carName);
        System.out.println("Brand: " + VehicleDetails.carBrand);
        System.out.println("Color: " + VehicleDetails.carColor);
        System.out.println("Price: " + VehicleDetails.carPrice);
        System.out.println("Fuel Type: " + VehicleDetails.fuelType);
        System.out.println("Seating Capacity: " + VehicleDetails.seatingCapacity);
        System.out.println("Mileage: " + VehicleDetails.mileage);
        System.out.println("Transmission: " + VehicleDetails.transmissionType);
        System.out.println("Engine Type: " + VehicleDetails.engineType);
        System.out.println("Model Year: " + VehicleDetails.modelYear);
        System.out.println("Registration No: " + VehicleDetails.registrationNumber);
        System.out.println("Owner Name: " + VehicleDetails.ownerName);
        System.out.println("Insurance Type: " + VehicleDetails.insuranceType);
        System.out.println("Road Tax: " + VehicleDetails.roadTax);
        System.out.println("Manufacturer Country: " + VehicleDetails.manufacturerCountry);
    }
}
