class Earph {

    static boolean power = false;
    static int volume = 5;

    static void powerOn(){
        power = true;
        System.out.println("Earphone ON");
    }

    static void powerOff(){
        power = false;
        System.out.println("Earphone OFF");
    }

    static void volumeUp(){
        if(power){
            if(volume < 8){
                volume++;
                System.out.println("Volume Increasing: " + volume);
            }else{
                System.out.println("Maximum Volume Reached");
            }
        }else{
            System.out.println("Turn ON Earphone first");
        }
    }

    static void volumeDown(){
        if(power){
            if(volume > 0){
                volume--;
                System.out.println("Volume Decreasing: " + volume);
            }else{
                System.out.println("Minimum Volume Reached");
            }
        }else{
            System.out.println("Turn ON Earphone first");
        }
    }
}