class Microwave{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Microwave ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Microwave OFF");
    }

    static void heatFood(){
        if(power){
            System.out.println("Heating Food...");
        }else{
            System.out.println("Turn ON Microwave first");
        }
    }
}