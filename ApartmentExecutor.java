public class ApartmentExecutor {
    public static void main(String[] args) {
        Apartment apt = new Apartment();
        Room r = new Room();
        r.type = "Master Room"; 
		r.area = 450.0; 
		r.windows = 3;
        apt.buildingName = "Skyline"; 
		apt.floorNumber = 12; 
		apt.primaryRoom = r;
        apt.getApartmentDetails();
    }
}