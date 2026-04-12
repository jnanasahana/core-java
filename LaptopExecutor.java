public class LaptopExecutor {
    public static void main(String[] args) {
        Laptop myLap = new Laptop();
        Processor intel = new Processor();
        myLap.brand = "Dell XPS";
        intel.model = "Intel i7";
        myLap.cpu = intel;
        myLap.getLaptopDetails();
    }
}