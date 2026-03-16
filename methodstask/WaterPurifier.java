class WaterPurifier{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Water Purifier ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Water Purifier OFF");
    }

    static void purifyWater(){
        if(power){
            System.out.println("Purifying Water...");
        }else{
            System.out.println("Turn ON Purifier first");
        }
    }
}