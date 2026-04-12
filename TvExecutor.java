class TvExecutor {
    public static void main(String[] args) {
        
        // t1
        Tv t1 = new Tv();
        t1.brand = "Sony";
        t1.screenSize = 55;
        t1.resolution = "4K OLED";
        t1.price = 145000;
        t1.isSmartTv = true;

        Remote r1 = new Remote();
        t1.remote = r1;
        r1.remoteType = "Bluetooth Smart";
        r1.hasVoiceControl = true;
        r1.batteryLevel = 90;
        r1.totalButtons = 15;
        r1.color = "Black";
        t1.showTvDetails();

        // t2
        Tv t2 = new Tv();
        t2.brand = "Samsung";
        t2.screenSize = 65;
        t2.resolution = "QLED";
        t2.price = 110000;
        t2.isSmartTv = true;

        Remote r2 = new Remote();
        t2.remote = r2;
        r2.remoteType = "Solar Cell";
        r2.hasVoiceControl = true;
        r2.batteryLevel = 100;
        r2.totalButtons = 12;
        r2.color = "Silver";
        t2.showTvDetails();

        // t3
        Tv t3 = new Tv();
        t3.brand = "LG";
        t3.screenSize = 43;
        t3.resolution = "Nanocell";
        t3.price = 45000;
        t3.isSmartTv = true;

        Remote r3 = new Remote();
        t3.remote = r3;
        r3.remoteType = "Magic Remote";
        r3.hasVoiceControl = true;
        r3.batteryLevel = 75;
        r3.totalButtons = 25;
        r3.color = "Black";
        t3.showTvDetails();

        // t4
        Tv t4 = new Tv();
        t4.brand = "Mi";
        t4.screenSize = 32;
        t4.resolution = "HD Ready";
        t4.price = 12000;
        t4.isSmartTv = true;

        Remote r4 = new Remote();
        t4.remote = r4;
        r4.remoteType = "IR Standard";
        r4.hasVoiceControl = false;
        r4.batteryLevel = 45;
        r4.totalButtons = 30;
        r4.color = "Grey";
        t4.showTvDetails();

        // t5
        Tv t5 = new Tv();
        t5.brand = "OnePlus";
        t5.screenSize = 50;
        t5.resolution = "4K LED";
        t5.price = 38000;
        t5.isSmartTv = true;

        Remote r5 = new Remote();
        t5.remote = r5;
        r5.remoteType = "Smart Hub";
        r5.hasVoiceControl = true;
        r5.batteryLevel = 88;
        r5.totalButtons = 10;
        r5.color = "Silver";
        t5.showTvDetails();

        // t6
        Tv t6 = new Tv();
        t6.brand = "TCL";
        t6.screenSize = 55;
        t6.resolution = "Mini LED";
        t6.price = 65000;
        t6.isSmartTv = true;

        Remote r6 = new Remote();
        t6.remote = r6;
        r6.remoteType = "Universal";
        r6.hasVoiceControl = true;
        r6.batteryLevel = 92;
        r6.totalButtons = 22;
        r6.color = "White";
        t6.showTvDetails();

        // t7
        Tv t7 = new Tv();
        t7.brand = "Hisense";
        t7.screenSize = 75;
        t7.resolution = "8K ULED";
        t7.price = 250000;
        t7.isSmartTv = true;

        Remote r7 = new Remote();
        t7.remote = r7;
        r7.remoteType = "Backlit Smart";
        r7.hasVoiceControl = true;
        r7.batteryLevel = 60;
        r7.totalButtons = 20;
        r7.color = "Charcoal";
        t7.showTvDetails();

        // t8
        Tv t8 = new Tv();
        t8.brand = "BPL";
        t8.screenSize = 24;
        t8.resolution = "LCD";
        t8.price = 8000;
        t8.isSmartTv = false;

        Remote r8 = new Remote();
        t8.remote = r8;
        r8.remoteType = "IR Basic";
        r8.hasVoiceControl = false;
        r8.batteryLevel = 30;
        r8.totalButtons = 45;
        r8.color = "Black";
        t8.showTvDetails();

        // t9
        Tv t9 = new Tv();
        t9.brand = "Panasonic";
        t9.screenSize = 55;
        t9.resolution = "IPS LED";
        t9.price = 55000;
        t9.isSmartTv = true;

        Remote r9 = new Remote();
        t9.remote = r9;
        r9.remoteType = "Standard Smart";
        r9.hasVoiceControl = true;
        r9.batteryLevel = 85;
        r9.totalButtons = 18;
        r9.color = "Black";
        t9.showTvDetails();

        // t10
        Tv t10 = new Tv();
        t10.brand = "Lloyd";
        t10.screenSize = 43;
        t10.resolution = "FHD";
        t10.price = 28000;
        t10.isSmartTv = true;

        Remote r10 = new Remote();
        t10.remote = r10;
        r10.remoteType = "IR Standard";
        r10.hasVoiceControl = false;
        r10.batteryLevel = 95;
        r10.totalButtons = 32;
        r10.color = "Black";
        t10.showTvDetails();

        // t11
        Tv t11 = new Tv();
        t11.brand = "Vizio";
        t11.screenSize = 58;
        t11.resolution = "4K V-Series";
        t11.price = 42000;
        t11.isSmartTv = true;

        Remote r11 = new Remote();
        t11.remote = r11;
        r11.remoteType = "Voice Remote";
        r11.hasVoiceControl = true;
        r11.batteryLevel = 70;
        r11.totalButtons = 14;
        r11.color = "Black";
        t11.showTvDetails();

        // t12
        Tv t12 = new Tv();
        t12.brand = "Philips";
        t12.screenSize = 50;
        t12.resolution = "Ambilight 4K";
        t12.price = 62000;
        t12.isSmartTv = true;

        Remote r12 = new Remote();
        t12.remote = r12;
        r12.remoteType = "Keyboard Remote";
        r12.hasVoiceControl = true;
        r12.batteryLevel = 80;
        r12.totalButtons = 60;
        r12.color = "Black";
        t12.showTvDetails();

        // t13
        Tv t13 = new Tv();
        t13.brand = "Toshiba";
        t13.screenSize = 43;
        t13.resolution = "C350 Series";
        t13.price = 30000;
        t13.isSmartTv = true;

        Remote r13 = new Remote();
        t13.remote = r13;
        r13.remoteType = "Fire TV Remote";
        r13.hasVoiceControl = true;
        r13.batteryLevel = 55;
        r13.totalButtons = 12;
        r13.color = "Black";
        t13.showTvDetails();

        // t14
        Tv t14 = new Tv();
        t14.brand = "Sharp";
        t14.screenSize = 60;
        t14.resolution = "Aquos 4K";
        t14.price = 85000;
        t14.isSmartTv = true;

        Remote r14 = new Remote();
        t14.remote = r14;
        r14.remoteType = "IR Smart";
        r14.hasVoiceControl = false;
        r14.batteryLevel = 40;
        r14.totalButtons = 28;
        r14.color = "Silver";
        t14.showTvDetails();

        // t15
        Tv t15 = new Tv();
        t15.brand = "Insignia";
        t15.screenSize = 39;
        t15.resolution = "HD LED";
        t15.price = 18000;
        t15.isSmartTv = false;

        Remote r15 = new Remote();
        t15.remote = r15;
        r15.remoteType = "Basic IR";
        r15.hasVoiceControl = false;
        r15.batteryLevel = 25;
        r15.totalButtons = 35;
        r15.color = "Black";
        t15.showTvDetails();

        // t16
        Tv t16 = new Tv();
        t16.brand = "Realme";
        t16.screenSize = 43;
        t16.resolution = "4K Smart";
        t16.price = 26000;
        t16.isSmartTv = true;

        Remote r16 = new Remote();
        t16.remote = r16;
        r16.remoteType = "Bluetooth Stick";
        r16.hasVoiceControl = true;
        r16.batteryLevel = 100;
        r16.totalButtons = 11;
        r16.color = "Black";
        t16.showTvDetails();

        // t17
        Tv t17 = new Tv();
        t17.brand = "Acer";
        t17.screenSize = 55;
        t17.resolution = "I-Series 4K";
        t17.price = 33000;
        t17.isSmartTv = true;

        Remote r17 = new Remote();
        t17.remote = r17;
        r17.remoteType = "Smart IR";
        r17.hasVoiceControl = true;
        r17.batteryLevel = 82;
        r17.totalButtons = 16;
        r17.color = "Black";
        t17.showTvDetails();

        // t18
        Tv t18 = new Tv();
        t18.brand = "Motorola";
        t18.screenSize = 50;
        t18.resolution = "Revou 2";
        t18.price = 35000;
        t18.isSmartTv = true;

        Remote r18 = new Remote();
        t18.remote = r18;
        r18.remoteType = "Android TV Remote";
        r18.hasVoiceControl = true;
        r18.batteryLevel = 91;
        r18.totalButtons = 13;
        r18.color = "White";
        t18.showTvDetails();

        // t19
        Tv t19 = new Tv();
        t19.brand = "Skyworth";
        t19.screenSize = 65;
        t19.resolution = "QLED 4K";
        t19.price = 78000;
        t19.isSmartTv = true;

        Remote r19 = new Remote();
        t19.remote = r19;
        r19.remoteType = "Smart Trackpad";
        r19.hasVoiceControl = true;
        r19.batteryLevel = 65;
        r19.totalButtons = 8;
        r19.color = "Grey";
        t19.showTvDetails();

        // t20
        Tv t20 = new Tv();
        t20.brand = "Nokia";
        t20.screenSize = 43;
        t20.resolution = "PureView FHD";
        t20.price = 24000;
        t20.isSmartTv = true;

        Remote r20 = new Remote();
        t20.remote = r20;
        r20.remoteType = "Bluetooth Hub";
        r20.hasVoiceControl = true;
        r20.batteryLevel = 77;
        r20.totalButtons = 19;
        r20.color = "Black";
        t20.showTvDetails();

        // t21
        Tv t21 = new Tv();
        t21.brand = "Sceptre";
        t21.screenSize = 50;
        t21.resolution = "4K UHD";
        t21.price = 22000;
        t21.isSmartTv = false;

        Remote r21 = new Remote();
        t21.remote = r21;
        r21.remoteType = "Standard IR";
        r21.hasVoiceControl = false;
        r21.batteryLevel = 50;
        r21.totalButtons = 40;
        r21.color = "Black";
        t21.showTvDetails();

        // t22
        Tv t22 = new Tv();
        t22.brand = "Onida";
        t22.screenSize = 32;
        t22.resolution = "Fire TV Edition";
        t22.price = 14000;
        t22.isSmartTv = true;

        Remote r22 = new Remote();
        t22.remote = r22;
        r22.remoteType = "Alexa Remote";
        r22.hasVoiceControl = true;
        r22.batteryLevel = 98;
        r22.totalButtons = 12;
        r22.color = "Black";
        t22.showTvDetails();

        // t23
        Tv t23 = new Tv();
        t23.brand = "Micromax";
        t23.screenSize = 40;
        t23.resolution = "Full HD";
        t23.price = 19000;
        t23.isSmartTv = true;

        Remote r23 = new Remote();
        t23.remote = r23;
        r23.remoteType = "IR Stick";
        r23.hasVoiceControl = false;
        r23.batteryLevel = 33;
        r23.totalButtons = 24;
        r23.color = "Black";
        t23.showTvDetails();

        // t24
        Tv t24 = new Tv();
        t24.brand = "Akai";
        t24.screenSize = 55;
        t24.resolution = "WebOS TV";
        t24.price = 41000;
        t24.isSmartTv = true;

        Remote r24 = new Remote();
        t24.remote = r24;
        r24.remoteType = "WebOS Magic";
        r24.hasVoiceControl = true;
        r24.batteryLevel = 89;
        r24.totalButtons = 26;
        r24.color = "White";
        t24.showTvDetails();

        // t25
        Tv t25 = new Tv();
        t25.brand = "Vu";
        t25.screenSize = 55;
        t25.resolution = "Masterpiece Glo";
        t25.price = 68000;
        t25.isSmartTv = true;

        Remote r25 = new Remote();
        t25.remote = r25;
        r25.remoteType = "Premium Smart";
        r25.hasVoiceControl = true;
        r25.batteryLevel = 72;
        r25.totalButtons = 14;
        r25.color = "Gold";
        t25.showTvDetails();

        // t26
        Tv t26 = new Tv();
        t26.brand = "AmazonBasics";
        t26.screenSize = 50;
        t26.resolution = "4K Fire TV";
        t26.price = 32000;
        t26.isSmartTv = true;

        Remote r26 = new Remote();
        t26.remote = r26;
        r26.remoteType = "Voice IR Hybrid";
        r26.hasVoiceControl = true;
        r26.batteryLevel = 100;
        r26.totalButtons = 13;
        r26.color = "Black";
        t26.showTvDetails();

        // t27
        Tv t27 = new Tv();
        t27.brand = "Element";
        t27.screenSize = 40;
        t27.resolution = "Roku TV";
        t27.price = 17000;
        t27.isSmartTv = true;

        Remote r27 = new Remote();
        t27.remote = r27;
        r27.remoteType = "Roku Remote";
        r27.hasVoiceControl = false;
        r27.batteryLevel = 58;
        r27.totalButtons = 16;
        r27.color = "Purple";
        t27.showTvDetails();

        // t28
        Tv t28 = new Tv();
        t28.brand = "Kodak";
        t28.screenSize = 43;
        t28.resolution = "Matrix QLED";
        t28.price = 24000;
        t28.isSmartTv = true;

        Remote r28 = new Remote();
        t28.remote = r28;
        r28.remoteType = "Smart IR";
        r28.hasVoiceControl = true;
        r28.batteryLevel = 84;
        r28.totalButtons = 20;
        r28.color = "Black";
        t28.showTvDetails();

        // t29
        Tv t29 = new Tv();
        t29.brand = "Bose";
        t29.screenSize = 55;
        t29.resolution = "VideoWave";
        t29.price = 300000;
        t29.isSmartTv = true;

        Remote r29 = new Remote();
        t29.remote = r29;
        r29.remoteType = "RF Clicker";
        r29.hasVoiceControl = true;
        r29.batteryLevel = 66;
        r29.totalButtons = 6;
        r29.color = "Black";
        t29.showTvDetails();
    }
}