class MobileExecutor {
    public static void main(String[] args) {
        // m1
        Mobile m1 = new Mobile();
        m1.brand = "Apple";
        m1.model = "iPhone 15 Pro";
        m1.ramGB = 8;
        m1.storageGB = 256;
        m1.price = 129900.00;
        Sim s1 = new Sim();
        s1.networkProvider = "Airtel";
        s1.simType = "eSIM";
        s1.phoneNumber = "9123456780";
        s1.is5GSupported = true;
        s1.talktimeBalance = 150.00;
        m1.sim = s1;
        m1.showMobileSpecs();

        // m2
        Mobile m2 = new Mobile();
        m2.brand = "Samsung";
        m2.model = "Galaxy S23 Ultra";
        m2.ramGB = 12;
        m2.storageGB = 512;
        m2.price = 115000.00;
        Sim s2 = new Sim();
        s2.networkProvider = "Jio";
        s2.simType = "Nano";
        s2.phoneNumber = "9876543210";
        s2.is5GSupported = true;
        s2.talktimeBalance = 45.50;
        m2.sim = s2;
        m2.showMobileSpecs();

        // m3
        Mobile m3 = new Mobile();
        m3.brand = "Google";
        m3.model = "Pixel 8";
        m3.ramGB = 8;
        m3.storageGB = 128;
        m3.price = 75000.00;
        Sim s3 = new Sim();
        s3.networkProvider = "VI";
        s3.simType = "Nano";
        s3.phoneNumber = "8899776655";
        s3.is5GSupported = false;
        s3.talktimeBalance = 10.00;
        m3.sim = s3;
        m3.showMobileSpecs();

        // m4
        Mobile m4 = new Mobile();
        m4.brand = "OnePlus";
        m4.model = "11R";
        m4.ramGB = 16;
        m4.storageGB = 256;
        m4.price = 45000.00;
        Sim s4 = new Sim();
        s4.networkProvider = "Jio";
        s4.simType = "Nano";
        s4.phoneNumber = "7766554433";
        s4.is5GSupported = true;
        s4.talktimeBalance = 200.00;
        m4.sim = s4;
        m4.showMobileSpecs();

        // m5
        Mobile m5 = new Mobile();
        m5.brand = "Nothing";
        m5.model = "Phone (2)";
        m5.ramGB = 12;
        m5.storageGB = 256;
        m5.price = 44999.00;
        Sim s5 = new Sim();
        s5.networkProvider = "Airtel";
        s5.simType = "Nano";
        s5.phoneNumber = "9900112233";
        s5.is5GSupported = true;
        s5.talktimeBalance = 500.00;
        m5.sim = s5;
        m5.showMobileSpecs();

        // m6
        Mobile m6 = new Mobile();
        m6.brand = "Xiaomi";
        m6.model = "Redmi Note 12";
        m6.ramGB = 6;
        m6.storageGB = 128;
        m6.price = 17999.00;
        Sim s6 = new Sim();
        s6.networkProvider = "BSNL";
        s6.simType = "Micro";
        s6.phoneNumber = "9448012345";
        s6.is5GSupported = false;
        s6.talktimeBalance = 25.00;
        m6.sim = s6;
        m6.showMobileSpecs();

        // m7
        Mobile m7 = new Mobile();
        m7.brand = "Vivo";
        m7.model = "V27 Pro";
        m7.ramGB = 8;
        m7.storageGB = 128;
        m7.price = 37000.00;
        Sim s7 = new Sim();
        s7.networkProvider = "Jio";
        s7.simType = "Nano";
        s7.phoneNumber = "7011223344";
        s7.is5GSupported = true;
        s7.talktimeBalance = 0.00;
        m7.sim = s7;
        m7.showMobileSpecs();

        // m8
        Mobile m8 = new Mobile();
        m8.brand = "Oppo";
        m8.model = "Reno 10";
        m8.ramGB = 8;
        m8.storageGB = 256;
        m8.price = 32000.00;
        Sim s8 = new Sim();
        s8.networkProvider = "Airtel";
        s8.simType = "eSIM";
        s8.phoneNumber = "9556677889";
        s8.is5GSupported = true;
        s8.talktimeBalance = 89.00;
        m8.sim = s8;
        m8.showMobileSpecs();

        // m9
        Mobile m9 = new Mobile();
        m9.brand = "Realme";
        m9.model = "GT Neo 3";
        m9.ramGB = 12;
        m9.storageGB = 256;
        m9.price = 35000.00;
        Sim s9 = new Sim();
        s9.networkProvider = "VI";
        s9.simType = "Nano";
        s9.phoneNumber = "8112233445";
        s9.is5GSupported = true;
        s9.talktimeBalance = 120.50;
        m9.sim = s9;
        m9.showMobileSpecs();

        // m10
        Mobile m10 = new Mobile();
        m10.brand = "Motorola";
        m10.model = "Edge 40";
        m10.ramGB = 8;
        m10.storageGB = 256;
        m10.price = 29999.00;
        Sim s10 = new Sim();
        s10.networkProvider = "Jio";
        s10.simType = "Nano";
        s10.phoneNumber = "6363123456";
        s10.is5GSupported = true;
        s10.talktimeBalance = 300.00;
        m10.sim = s10;
        m10.showMobileSpecs();
    }
}