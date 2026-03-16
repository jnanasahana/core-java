class ElectricScooter{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Electric Scooter ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Electric Scooter OFF");
    }

    static void startRide(){
        if(power){
            System.out.println("Scooter Riding Started...");
        }else{
            System.out.println("Turn ON Scooter first");
        }
    }
}