class Printer{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Printer ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Printer OFF");
    }

    static void printDocument(){
        if(power){
            System.out.println("Printing Document...");
        }else{
            System.out.println("Turn ON Printer first");
        }
    }
}