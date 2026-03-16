class ElectricKettle{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Kettle ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Kettle OFF");
    }

    static void boilWater(){
        if(power){
            System.out.println("Water Boiling...");
        }else{
            System.out.println("Turn ON Kettle first");
        }
    }
}