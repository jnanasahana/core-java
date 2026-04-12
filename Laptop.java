class Laptop {
    String brand;
    Processor cpu;
    public void getLaptopDetails() {
		System.out.println("Laptop method is invoked");
        System.out.println("Laptop Brand: " + brand);
        cpu.process();
    }
}