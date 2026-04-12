class Apartment {
    String buildingName;
    int floorNumber;
    Room primaryRoom;

    public void getApartmentDetails() {
        System.out.println("Apartment: " + buildingName ); 
		System.out.println(" Floor: " + floorNumber);
        primaryRoom.getRoomDetails();
    }
}