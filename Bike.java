class Bike {
    String bikeName;
    Engine engine;
    public void getBikeDetails() {
		System.out.println("Bike method is invoked");
        System.out.println("Starting bike: " + bikeName);
        engine.rev();
    }
}
