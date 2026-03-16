class Tablet{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Tablet ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Tablet OFF");
    }

    static void openApp(){
        if(power){
            System.out.println("Opening App...");
        }else{
            System.out.println("Turn ON Tablet first");
        }
    }
}