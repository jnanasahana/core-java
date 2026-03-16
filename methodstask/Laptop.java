class Laptop{

    static boolean power = false;

    static void powerOn(){
        power = true;
        System.out.println("Laptop ON");
    }

    static void powerOff(){
        power = false;
        System.out.println("Laptop OFF");
    }

    static void openSoftware(){
        if(power){
            System.out.println("Opening Software...");
        }else{
            System.out.println("Turn ON Laptop first");
        }
    }
}