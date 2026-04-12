public class TruckExecutor {
    public static void main(String[] args) {
        Truck t = new Truck();
        Driver d = new Driver();
        d.name = "Mike"; 
		d.licenseID = "TX-998"; 
		d.experienceYears = 10;
        t.plateNumber = "ABC-1234"; 
		t.loadCapacity = 15.5; 
		t.assignedDriver = d;
        t.getTruckDetails();
    }
}