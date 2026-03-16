class Refrigerator{

    static boolean power=false;
    static int temperature=5;

    static void powerOn(){
        power=true;
        System.out.println("Refrigerator ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Refrigerator OFF");
    }

    static void cool(){
        if(power){
            System.out.println("Cooling Food...");
        }else{
            System.out.println("Turn ON Refrigerator first");
        }
    }

    static void tempDown(){
        if(power){
            temperature--;
            System.out.println("Temperature: "+temperature);
        }else{
            System.out.println("Turn ON Refrigerator first");
        }
    }
}