class Camera{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Camera ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Camera OFF");
    }

    static void takePhoto(){
        if(power){
            System.out.println("Photo Captured");
        }else{
            System.out.println("Turn ON Camera first");
        }
    }
}