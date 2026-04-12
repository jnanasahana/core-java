public class BikeExecutor {
    public static void main(String[] args) {
        Bike b = new Bike();
        Engine e = new Engine();
        b.bikeName = "Ninja 650";
        e.cc = "650cc";
        b.engine = e;
        b.getBikeDetails();
				System.out.println("Ended");

    }
}