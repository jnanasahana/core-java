class ElectricHeater{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Electric Heater ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Electric Heater OFF");
    }

    static void heatRoom(){
        if(power){
            System.out.println("Heating Room...");
        }else{
            System.out.println("Turn ON Heater first");
        }
    }
}