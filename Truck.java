class Truck {
    String plateNumber;
    double loadCapacity;
    Driver assignedDriver;

    public void getTruckDetails() {
        System.out.println("Truck Plate: " + plateNumber );
		System.out.println("Capacity: " + loadCapacity);
        assignedDriver.getDriverDetails();
    }
}