class FactoryExecutor {
    public static void main(String[] args) {
        
        // f1
        Factory f1 = new Factory();
        f1.factoryName = "Tata Steel";
        f1.ownerName = "N. Chandrasekaran";
        f1.gstNumber = "29AAAAA0001A1Z1";
        f1.totalEmployees = 5000;

        Machine m1 = new Machine();
        f1.machine = m1;
        m1.machineId = "MAC-001";
        m1.machineType = "Blast Furnace";
        m1.powerConsumption = 1500.5;
        m1.lastServiceDate = "2024-01-10";
        m1.isAutomationEnabled = true;
        f1.showFactoryDetails();

        // f2
        Factory f2 = new Factory();
        f2.factoryName = "Reliance Textiles";
        f2.ownerName = "Mukesh Ambani";
        f2.gstNumber = "27BBBBB1111B1Z2";
        f2.totalEmployees = 3000;

        Machine m2 = new Machine();
        f2.machine = m2;
        m2.machineId = "MAC-002";
        m2.machineType = "Power Loom";
        m2.powerConsumption = 45.0;
        m2.lastServiceDate = "2023-12-15";
        m2.isAutomationEnabled = true;
        f2.showFactoryDetails();

        // f3
        Factory f3 = new Factory();
        f3.factoryName = "Britannia Foods";
        f3.ownerName = "Varun Berry";
        f3.gstNumber = "19CCCCC2222C1Z3";
        f3.totalEmployees = 1200;

        Machine m3 = new Machine();
        f3.machine = m3;
        m3.machineId = "MAC-003";
        m3.machineType = "Industrial Oven";
        m3.powerConsumption = 250.0;
        m3.lastServiceDate = "2024-02-01";
        m3.isAutomationEnabled = true;
        f3.showFactoryDetails();

        // f4
        Factory f4 = new Factory();
        f4.factoryName = "Toyota Kirloskar";
        f4.ownerName = "Vikram Kirloskar";
        f4.gstNumber = "29DDDDD3333D1Z4";
        f4.totalEmployees = 4500;

        Machine m4 = new Machine();
        f4.machine = m4;
        m4.machineId = "MAC-004";
        m4.machineType = "Robotic Arm";
        m4.powerConsumption = 85.5;
        m4.lastServiceDate = "2024-03-20";
        m4.isAutomationEnabled = true;
        f4.showFactoryDetails();

        // f5
        Factory f5 = new Factory();
        f5.factoryName = "Amul Dairy";
        f5.ownerName = "Jayen Mehta";
        f5.gstNumber = "24EEEEE4444E1Z5";
        f5.totalEmployees = 800;

        Machine m5 = new Machine();
        f5.machine = m5;
        m5.machineId = "MAC-005";
        m5.machineType = "Pasteurizer";
        m5.powerConsumption = 120.0;
        m5.lastServiceDate = "2024-01-05";
        m5.isAutomationEnabled = false;
        f5.showFactoryDetails();

        // f6
        Factory f6 = new Factory();
        f6.factoryName = "BHEL";
        f6.ownerName = "K.S. Murthy";
        f6.gstNumber = "09FFFFF5555F1Z6";
        f6.totalEmployees = 10000;

        Machine m6 = new Machine();
        f6.machine = m6;
        m6.machineId = "MAC-006";
        m6.machineType = "Turbine Lathe";
        m6.powerConsumption = 2000.0;
        m6.lastServiceDate = "2023-11-30";
        m6.isAutomationEnabled = true;
        f6.showFactoryDetails();

        // f7
        Factory f7 = new Factory();
        f7.factoryName = "Asian Paints";
        f7.ownerName = "Amit Syngle";
        f7.gstNumber = "27GGGGG6666G1Z7";
        f7.totalEmployees = 2500;

        Machine m7 = new Machine();
        f7.machine = m7;
        m7.machineId = "MAC-007";
        m7.machineType = "Mixing Tank";
        m7.powerConsumption = 300.0;
        m7.lastServiceDate = "2024-02-14";
        m7.isAutomationEnabled = true;
        f7.showFactoryDetails();

        // f8
        Factory f8 = new Factory();
        f8.factoryName = "HAL";
        f8.ownerName = "C.B. Ananthakrishnan";
        f8.gstNumber = "29HHHHH7777H1Z8";
        f8.totalEmployees = 15000;

        Machine m8 = new Machine();
        f8.machine = m8;
        m8.machineId = "MAC-008";
        m8.machineType = "CNC Milling";
        m8.powerConsumption = 55.0;
        m8.lastServiceDate = "2024-03-01";
        m8.isAutomationEnabled = true;
        f8.showFactoryDetails();

        // f9
        Factory f9 = new Factory();
        f9.factoryName = "JK Cement";
        f9.ownerName = "Raghavpat Singhania";
        f9.gstNumber = "08IIIII8888I1Z9";
        f9.totalEmployees = 1800;

        Machine m9 = new Machine();
        f9.machine = m9;
        m9.machineId = "MAC-009";
        m9.machineType = "Crusher";
        m9.powerConsumption = 500.0;
        m9.lastServiceDate = "2024-01-25";
        m9.isAutomationEnabled = false;
        f9.showFactoryDetails();

        // f10
        Factory f10 = new Factory();
        f10.factoryName = "Hero MotoCorp";
        f10.ownerName = "Pawan Munjal";
        f10.gstNumber = "06JJJJJ9999J1Z0";
        f10.totalEmployees = 6000;

        Machine m10 = new Machine();
        f10.machine = m10;
        m10.machineId = "MAC-010";
        m10.machineType = "Assembly Line";
        m10.powerConsumption = 110.0;
        m10.lastServiceDate = "2024-03-10";
        m10.isAutomationEnabled = true;
        f10.showFactoryDetails();

        // f11
        Factory f11 = new Factory();
        f11.factoryName = "L&T Construction";
        f11.ownerName = "S.N. Subrahmanyan";
        f11.gstNumber = "27KKKKK0000K1ZA";
        f11.totalEmployees = 40000;

        Machine m11 = new Machine();
        f11.machine = m11;
        m11.machineId = "MAC-011";
        m11.machineType = "Concrete Mixer";
        m11.powerConsumption = 75.0;
        m11.lastServiceDate = "2024-02-28";
        m11.isAutomationEnabled = false;
        f11.showFactoryDetails();

        // f12
        Factory f12 = new Factory();
        f12.factoryName = "ITC Paperboards";
        f12.ownerName = "Sanjiv Puri";
        f12.gstNumber = "36LLLLL1111L1ZB";
        f12.totalEmployees = 2200;

        Machine m12 = new Machine();
        f12.machine = m12;
        m12.machineId = "MAC-012";
        m12.machineType = "Pulping Machine";
        m12.powerConsumption = 400.5;
        m12.lastServiceDate = "2024-01-18";
        m12.isAutomationEnabled = true;
        f12.showFactoryDetails();

        // f13
        Factory f13 = new Factory();
        f13.factoryName = "Godrej Consumer";
        f13.ownerName = "Nisaba Godrej";
        f13.gstNumber = "27MMMMM2222M1ZC";
        f13.totalEmployees = 1500;

        Machine m13 = new Machine();
        f13.machine = m13;
        m13.machineId = "MAC-013";
        m13.machineType = "Soap Stamper";
        m13.powerConsumption = 25.0;
        m13.lastServiceDate = "2024-03-05";
        m13.isAutomationEnabled = true;
        f13.showFactoryDetails();

        // f14
        Factory f14 = new Factory();
        f14.factoryName = "Cipla Pharma";
        f14.ownerName = "Umang Vohra";
        f14.gstNumber = "27NNNNN3333N1ZD";
        f14.totalEmployees = 5000;

        Machine m14 = new Machine();
        f14.machine = m14;
        m14.machineId = "MAC-014";
        m14.machineType = "Tablet Press";
        m14.powerConsumption = 15.0;
        m14.lastServiceDate = "2024-03-25";
        m14.isAutomationEnabled = true;
        f14.showFactoryDetails();

        // f15
        Factory f15 = new Factory();
        f15.factoryName = "Maruti Suzuki";
        f15.ownerName = "Hisashi Takeuchi";
        f15.gstNumber = "06OOOOO4444O1ZE";
        f15.totalEmployees = 12000;

        Machine m15 = new Machine();
        f15.machine = m15;
        m15.machineId = "MAC-015";
        m15.machineType = "Paint Robot";
        m15.powerConsumption = 95.0;
        m15.lastServiceDate = "2024-01-30";
        m15.isAutomationEnabled = true;
        f15.showFactoryDetails();

        // f16
        Factory f16 = new Factory();
        f16.factoryName = "UltraTech Cement";
        f16.ownerName = "K.C. Jhanwar";
        f16.gstNumber = "27PPPPP5555P1ZF";
        f16.totalEmployees = 3500;

        Machine m16 = new Machine();
        f16.machine = m16;
        m16.machineId = "MAC-016";
        m16.machineType = "Kiln";
        m16.powerConsumption = 3000.0;
        m16.lastServiceDate = "2023-12-01";
        m16.isAutomationEnabled = true;
        f16.showFactoryDetails();

        // f17
        Factory f17 = new Factory();
        f17.factoryName = "Wipro Consumer";
        f17.ownerName = "Vineet Agrawal";
        f17.gstNumber = "29QQQQQ6666Q1ZG";
        f17.totalEmployees = 2000;

        Machine m17 = new Machine();
        f17.machine = m17;
        m17.machineId = "MAC-017";
        m17.machineType = "Packaging Unit";
        m17.powerConsumption = 12.5;
        m17.lastServiceDate = "2024-02-10";
        m17.isAutomationEnabled = true;
        f17.showFactoryDetails();

        // f18
        Factory f18 = new Factory();
        f18.factoryName = "Bosch India";
        f18.ownerName = "Guruprasad Mudlapur";
        f18.gstNumber = "29RRRRR7777R1ZH";
        f18.totalEmployees = 8000;

        Machine m18 = new Machine();
        f18.machine = m18;
        m18.machineId = "MAC-018";
        m18.machineType = "Injection Molding";
        m18.powerConsumption = 180.0;
        m18.lastServiceDate = "2024-03-15";
        m18.isAutomationEnabled = true;
        f18.showFactoryDetails();

        // f19
        Factory f19 = new Factory();
        f19.factoryName = "MRF Tyres";
        f19.ownerName = "K.M. Mammen";
        f19.gstNumber = "33SSSSS8888S1ZI";
        f19.totalEmployees = 4000;

        Machine m19 = new Machine();
        f19.machine = m19;
        m19.machineId = "MAC-019";
        m19.machineType = "Vulcanizer";
        m19.powerConsumption = 600.0;
        m19.lastServiceDate = "2024-01-12";
        m19.isAutomationEnabled = true;
        f19.showFactoryDetails();

        // f20
        Factory f20 = new Factory();
        f20.factoryName = "Dabur India";
        f20.ownerName = "Mohit Malhotra";
        f20.gstNumber = "07TTTTT9999T1ZJ";
        f20.totalEmployees = 3200;

        Machine m20 = new Machine();
        f20.machine = m20;
        m20.machineId = "MAC-020";
        m20.machineType = "Bottle Filler";
        m20.powerConsumption = 30.0;
        m20.lastServiceDate = "2024-02-20";
        m20.isAutomationEnabled = true;
        f20.showFactoryDetails();

        // f21
        Factory f21 = new Factory();
        f21.factoryName = "JSW Steel";
        f21.ownerName = "Sajjan Jindal";
        f21.gstNumber = "29UUUUU0000U1ZK";
        f21.totalEmployees = 7500;

        Machine m21 = new Machine();
        f21.machine = m21;
        m21.machineId = "MAC-021";
        m21.machineType = "Rolling Mill";
        m21.powerConsumption = 2200.0;
        m21.lastServiceDate = "2024-03-05";
        m21.isAutomationEnabled = true;
        f21.showFactoryDetails();

        // f22
        Factory f22 = new Factory();
        f22.factoryName = "Nestle India";
        f22.ownerName = "Suresh Narayanan";
        f22.gstNumber = "06VVVVV1111V1ZL";
        f22.totalEmployees = 2800;

        Machine m22 = new Machine();
        f22.machine = m22;
        m22.machineId = "MAC-022";
        m22.machineType = "Noodle Extruder";
        m22.powerConsumption = 80.0;
        m22.lastServiceDate = "2024-01-22";
        m22.isAutomationEnabled = true;
        f22.showFactoryDetails();

        // f23
        Factory f23 = new Factory();
        f23.factoryName = "Hyundai India";
        f23.ownerName = "Un Soo Kim";
        f23.gstNumber = "33WWWWW2222W1ZM";
        f23.totalEmployees = 5500;

        Machine m23 = new Machine();
        f23.machine = m23;
        m23.machineId = "MAC-023";
        m23.machineType = "Welding Robot";
        m23.powerConsumption = 140.0;
        m23.lastServiceDate = "2024-02-18";
        m23.isAutomationEnabled = true;
        f23.showFactoryDetails();

        // f24
        Factory f24 = new Factory();
        f24.factoryName = "Hindustan Zinc";
        f24.ownerName = "Arun Misra";
        f24.gstNumber = "08XXXXX3333X1ZN";
        f24.totalEmployees = 3000;

        Machine m24 = new Machine();
        f24.machine = m24;
        m24.machineId = "MAC-024";
        m24.machineType = "Ball Mill";
        m24.powerConsumption = 800.0;
        m24.lastServiceDate = "2024-03-12";
        m24.isAutomationEnabled = true;
        f24.showFactoryDetails();

        // f25
        Factory f25 = new Factory();
        f25.factoryName = "Bajaj Auto";
        f25.ownerName = "Rajiv Bajaj";
        f25.gstNumber = "27YYYYY4444Y1ZO";
        f25.totalEmployees = 9000;

        Machine m25 = new Machine();
        f25.machine = m25;
        m25.machineId = "MAC-025";
        m25.machineType = "Crankshaft Grinder";
        m25.powerConsumption = 65.0;
        m25.lastServiceDate = "2024-01-15";
        m25.isAutomationEnabled = true;
        f25.showFactoryDetails();

        // f26
        Factory f26 = new Factory();
        f26.factoryName = "HUL";
        f26.ownerName = "Rohit Jawa";
        f26.gstNumber = "27ZZZZZ5555Z1ZP";
        f26.totalEmployees = 4500;

        Machine m26 = new Machine();
        f26.machine = m26;
        m26.machineId = "MAC-026";
        m26.machineType = "Shampoo Mixer";
        m26.powerConsumption = 45.5;
        m26.lastServiceDate = "2024-02-05";
        m26.isAutomationEnabled = true;
        f26.showFactoryDetails();

        // f27
        Factory f27 = new Factory();
        f27.factoryName = "Adani Wilmar";
        f27.ownerName = "Angshu Mallick";
        f27.gstNumber = "24AAAAA1111B2Z2";
        f27.totalEmployees = 1400;

        Machine m27 = new Machine();
        f27.machine = m27;
        m27.machineId = "MAC-027";
        m27.machineType = "Oil Refiner";
        m27.powerConsumption = 1200.0;
        m27.lastServiceDate = "2024-03-01";
        m27.isAutomationEnabled = true;
        f27.showFactoryDetails();

        // f28
        Factory f28 = new Factory();
        f28.factoryName = "TVS Motor";
        f28.ownerName = "Sudarshan Venu";
        f28.gstNumber = "33BBBBB2222C3Z3";
        f28.totalEmployees = 5000;

        Machine m28 = new Machine();
        f28.machine = m28;
        m28.machineId = "MAC-028";
        m28.machineType = "Engine Tester";
        m28.powerConsumption = 35.0;
        m28.lastServiceDate = "2024-02-25";
        m28.isAutomationEnabled = true;
        f28.showFactoryDetails();

        // f29
        Factory f29 = new Factory();
        f29.factoryName = "Vedanta";
        f29.ownerName = "Anil Agarwal";
        f29.gstNumber = "08CCCCC3333D4Z4";
        f29.totalEmployees = 25000;

        Machine m29 = new Machine();
        f29.machine = m29;
        m29.machineId = "MAC-029";
        m29.machineType = "Smelter";
        m29.powerConsumption = 5000.0;
        m29.lastServiceDate = "2023-10-10";
        m29.isAutomationEnabled = true;
        f29.showFactoryDetails();
    }
}