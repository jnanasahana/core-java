class AirConditioner {

    static boolean power = false;
    static int temperature = 24;

    static void powerOn(){
        power = true;
        System.out.println("AC ON");
    }

    static void powerOff(){
        power = false;
        System.out.println("AC OFF");
    }

    static void tempUp(){
        if(power){
            temperature++;
            System.out.println("Temperature Increased: " + temperature);
        }else{
            System.out.println("Turn ON AC first");
        }
    }

    static void tempDown(){
        if(power){
            temperature--;
            System.out.println("Temperature Decreased: " + temperature);
        }else{
            System.out.println("Turn ON AC first");
        }
    }
}