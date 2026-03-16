class BluetoothHeadset{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Bluetooth Headset ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Bluetooth Headset OFF");
    }

    static void playMusic(){
        if(power){
            System.out.println("Playing Music...");
        }else{
            System.out.println("Turn ON Headset first");
        }
    }
}