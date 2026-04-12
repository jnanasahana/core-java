class DoorExecutor {
    public static void main(String[] args) {
        
        // d1
        Door d1 = new Door();
        d1.material = "Mahogany Wood";
        d1.height = 7.0;
        d1.width = 3.5;
        d1.color = "Dark Brown";
        d1.isOpen = false;

        Lock l1 = new Lock();
        d1.lock = l1;
        l1.lockType = "Biometric";
        l1.brand = "Samsung";
        l1.isSmartLock = true;
        l1.keyCode = "Fingerprint";
        l1.securityLevel = 10;
        d1.showDoorStatus();

        // d2
        Door d2 = new Door();
        d2.material = "Reinforced Steel";
        d2.height = 8.0;
        d2.width = 4.0;
        d2.color = "Grey";
        d2.isOpen = false;

        Lock l2 = new Lock();
        d2.lock = l2;
        l2.lockType = "Deadbolt";
        l2.brand = "Yale";
        l2.isSmartLock = false;
        l2.keyCode = "Key-992";
        l2.securityLevel = 9;
        d2.showDoorStatus();

        // d3
        Door d3 = new Door();
        d3.material = "Tempered Glass";
        d3.height = 6.5;
        d3.width = 3.0;
        d3.color = "Transparent";
        d3.isOpen = true;

        Lock l3 = new Lock();
        d3.lock = l3;
        l3.lockType = "Magnetic";
        l3.brand = "Assa Abloy";
        l3.isSmartLock = true;
        l3.keyCode = "RFID-Card";
        l3.securityLevel = 7;
        d3.showDoorStatus();

        // d4
        Door d4 = new Door();
        d4.material = "Oak";
        d4.height = 7.0;
        d4.width = 3.0;
        d4.color = "Natural";
        d4.isOpen = false;

        Lock l4 = new Lock();
        d4.lock = l4;
        l4.lockType = "Knob Lock";
        l4.brand = "Kwikset";
        l4.isSmartLock = false;
        l4.keyCode = "Key-101";
        l4.securityLevel = 4;
        d4.showDoorStatus();

        // d5
        Door d5 = new Door();
        d5.material = "Iron";
        d5.height = 9.0;
        d5.width = 5.0;
        d5.color = "Black";
        d5.isOpen = false;

        Lock l5 = new Lock();
        d5.lock = l5;
        l5.lockType = "Padlock";
        l5.brand = "Godrej";
        l5.isSmartLock = false;
        l5.keyCode = "Heavy-Duty-3";
        l5.securityLevel = 8;
        d5.showDoorStatus();

        // d6
        Door d6 = new Door();
        d6.material = "PVC";
        d6.height = 6.0;
        d6.width = 2.5;
        d6.color = "White";
        d6.isOpen = true;

        Lock l6 = new Lock();
        d6.lock = l6;
        l6.lockType = "Latch";
        l6.brand = "Local";
        l6.isSmartLock = false;
        l6.keyCode = "None";
        l6.securityLevel = 2;
        d6.showDoorStatus();

        // d7
        Door d7 = new Door();
        d7.material = "Aluminum";
        d7.height = 7.0;
        d7.width = 3.0;
        d7.color = "Silver";
        d7.isOpen = false;

        Lock l7 = new Lock();
        d7.lock = l7;
        l7.lockType = "Keypad";
        l7.brand = "August";
        l7.isSmartLock = true;
        l7.keyCode = "4455#";
        l7.securityLevel = 8;
        d7.showDoorStatus();

        // d8
        Door d8 = new Door();
        d8.material = "Teak";
        d8.height = 7.5;
        d8.width = 3.5;
        d8.color = "Golden Brown";
        d8.isOpen = false;

        Lock l8 = new Lock();
        d8.lock = l8;
        l8.lockType = "Mortise";
        l8.brand = "Schlage";
        l8.isSmartLock = false;
        l8.keyCode = "S-880";
        l8.securityLevel = 7;
        d8.showDoorStatus();

        // d9
        Door d9 = new Door();
        d9.material = "Fiberglass";
        d9.height = 7.0;
        d9.width = 3.2;
        d9.color = "Blue";
        d9.isOpen = true;

        Lock l9 = new Lock();
        d9.lock = l9;
        l9.lockType = "Cam Lock";
        l9.brand = "Master Lock";
        l9.isSmartLock = false;
        l9.keyCode = "M-22";
        l9.securityLevel = 5;
        d9.showDoorStatus();

        // d10
        Door d10 = new Door();
        d10.material = "Plywood";
        d10.height = 6.8;
        d10.width = 2.8;
        d10.color = "Tan";
        d10.isOpen = false;

        Lock l10 = new Lock();
        d10.lock = l10;
        l10.lockType = "Chain Lock";
        l10.brand = "Defender";
        l10.isSmartLock = false;
        l10.keyCode = "Manual";
        l10.securityLevel = 3;
        d10.showDoorStatus();

        // d11
        Door d11 = new Door();
        d11.material = "Steel";
        d11.height = 7.2;
        d11.width = 3.0;
        d11.color = "Red";
        d11.isOpen = false;

        Lock l11 = new Lock();
        d11.lock = l11;
        l11.lockType = "Smart Padlock";
        l11.brand = "Igloohome";
        l11.isSmartLock = true;
        l11.keyCode = "Bluetooth";
        l11.securityLevel = 8;
        d11.showDoorStatus();

        // d12
        Door d12 = new Door();
        d12.material = "Bamboo";
        d12.height = 6.5;
        d12.width = 2.5;
        d12.color = "Pale Green";
        d12.isOpen = true;

        Lock l12 = new Lock();
        d12.lock = l12;
        l12.lockType = "Slide Bolt";
        l12.brand = "Generic";
        l12.isSmartLock = false;
        l12.keyCode = "Slide";
        l12.securityLevel = 1;
        d12.showDoorStatus();

        // d13
        Door d13 = new Door();
        d13.material = "Copper Plate";
        d13.height = 8.5;
        d13.width = 4.5;
        d13.color = "Bronze";
        d13.isOpen = false;

        Lock l13 = new Lock();
        d13.lock = l13;
        l13.lockType = "Multi-point";
        l13.brand = "Winkhaus";
        l13.isSmartLock = false;
        l13.keyCode = "W-Multi";
        l13.securityLevel = 10;
        d13.showDoorStatus();

        // d14
        Door d14 = new Door();
        d14.material = "Pine";
        d14.height = 7.0;
        d14.width = 3.0;
        d14.color = "Light Yellow";
        d14.isOpen = false;

        Lock l14 = new Lock();
        d14.lock = l14;
        l14.lockType = "Rim Lock";
        l14.brand = "Era";
        l14.isSmartLock = false;
        l14.keyCode = "E-90";
        l14.securityLevel = 6;
        d14.showDoorStatus();

        // d15
        Door d15 = new Door();
        d15.material = "Frost Glass";
        d15.height = 7.0;
        d15.width = 3.0;
        d15.color = "White Glow";
        d15.isOpen = true;

        Lock l15 = new Lock();
        d15.lock = l15;
        l15.lockType = "Wifi-Enabled";
        l15.brand = "Wyze";
        l15.isSmartLock = true;
        l15.keyCode = "App-Unlock";
        l15.securityLevel = 8;
        d15.showDoorStatus();

        // d16
        Door d16 = new Door();
        d16.material = "Walnut";
        d16.height = 7.4;
        d16.width = 3.6;
        d16.color = "Dark Chocolate";
        d16.isOpen = false;

        Lock l16 = new Lock();
        d16.lock = l16;
        l16.lockType = "Keypad Lever";
        l16.brand = "Ultraloq";
        l16.isSmartLock = true;
        l16.keyCode = "89012";
        l16.securityLevel = 9;
        d16.showDoorStatus();

        // d17
        Door d17 = new Door();
        d17.material = "Stone Veneer";
        d17.height = 8.0;
        d17.width = 4.0;
        d17.color = "Slate";
        d17.isOpen = false;

        Lock l17 = new Lock();
        d17.lock = l17;
        l17.lockType = "T-Handle";
        l17.brand = "Fort";
        l17.isSmartLock = false;
        l17.keyCode = "F-Stone";
        l17.securityLevel = 7;
        d17.showDoorStatus();

        // d18
        Door d18 = new Door();
        d18.material = "Birch";
        d18.height = 6.9;
        d18.width = 2.9;
        d18.color = "Cream";
        d18.isOpen = true;

        Lock l18 = new Lock();
        d18.lock = l18;
        l18.lockType = "Euro Cylinder";
        l18.brand = "Brisant";
        l18.isSmartLock = false;
        l18.keyCode = "Ultion-3";
        l18.securityLevel = 10;
        d18.showDoorStatus();

        // d19
        Door d19 = new Door();
        d19.material = "Titanium Shell";
        d19.height = 10.0;
        d19.width = 6.0;
        d19.color = "Metallic";
        d19.isOpen = false;

        Lock l19 = new Lock();
        d19.lock = l19;
        l19.lockType = "Vault Lock";
        l19.brand = "Sargent";
        l19.isSmartLock = false;
        l19.keyCode = "Dial-Combo";
        l19.securityLevel = 10;
        d19.showDoorStatus();

        // d20
        Door d20 = new Door();
        d20.material = "Composite";
        d20.height = 7.0;
        d20.width = 3.2;
        d20.color = "Anthracite";
        d20.isOpen = false;

        Lock l20 = new Lock();
        d20.lock = l20;
        l20.lockType = "Auto-Lock";
        l20.brand = "Level";
        l20.isSmartLock = true;
        l20.keyCode = "HomeKit";
        l20.securityLevel = 8;
        d20.showDoorStatus();

        // d21
        Door d21 = new Door();
        d21.material = "Wrought Iron";
        d21.height = 8.2;
        d21.width = 3.8;
        d21.color = "Rust Brown";
        d21.isOpen = true;

        Lock l21 = new Lock();
        d21.lock = l21;
        l21.lockType = "Lever Handle";
        l21.brand = "Baldwin";
        l21.isSmartLock = false;
        l21.keyCode = "B-88";
        l21.securityLevel = 6;
        d21.showDoorStatus();

        // d22
        Door d22 = new Door();
        d22.material = "MDF";
        d22.height = 6.7;
        d22.width = 2.7;
        d22.color = "Pink";
        d22.isOpen = false;

        Lock l22 = new Lock();
        d22.lock = l22;
        l22.lockType = "Privacy Bolt";
        l22.brand = "Copper Creek";
        l22.isSmartLock = false;
        l22.keyCode = "Interior";
        l22.securityLevel = 2;
        d22.showDoorStatus();

        // d23
        Door d23 = new Door();
        d23.material = "Lead Lined";
        d23.height = 7.5;
        d23.width = 3.5;
        d23.color = "Dull Grey";
        d23.isOpen = false;

        Lock l23 = new Lock();
        d23.lock = l23;
        l23.lockType = "Electronic Strike";
        l23.brand = "HES";
        l23.isSmartLock = true;
        l23.keyCode = "Proxy-Chip";
        l23.securityLevel = 9;
        d23.showDoorStatus();

        // d24
        Door d24 = new Door();
        d24.material = "Cherry Wood";
        d24.height = 7.0;
        d24.width = 3.0;
        d24.color = "Deep Red";
        d24.isOpen = true;

        Lock l24 = new Lock();
        d24.lock = l24;
        l24.lockType = "Vintage Lock";
        l24.brand = "Antique";
        l24.isSmartLock = false;
        l24.keyCode = "Skeleton-Key";
        l24.securityLevel = 4;
        d24.showDoorStatus();

        // d25
        Door d25 = new Door();
        d25.material = "Carbon Fiber";
        d25.height = 7.0;
        d25.width = 3.0;
        d25.color = "Patterned Black";
        d25.isOpen = false;

        Lock l25 = new Lock();
        d25.lock = l25;
        l25.lockType = "Invisible Lock";
        l25.brand = "Candy";
        l25.isSmartLock = true;
        l25.keyCode = "Voice-Command";
        l25.securityLevel = 9;
        d25.showDoorStatus();

        // d26
        Door d26 = new Door();
        d26.material = "Plexiglass";
        d26.height = 6.0;
        d26.width = 2.0;
        d26.color = "Frosted";
        d26.isOpen = true;

        Lock l26 = new Lock();
        d26.lock = l26;
        l26.lockType = "Spring Latch";
        l26.brand = "National";
        l26.isSmartLock = false;
        l26.keyCode = "Spring";
        l26.securityLevel = 3;
        d26.showDoorStatus();

        // d27
        Door d27 = new Door();
        d27.material = "Double Wood";
        d27.height = 8.0;
        d27.width = 5.0;
        d27.color = "Oak Polish";
        d27.isOpen = false;

        Lock l27 = new Lock();
        d27.lock = l27;
        l27.lockType = "Dual Deadbolt";
        l27.brand = "Medeco";
        l27.isSmartLock = false;
        l27.keyCode = "M-High";
        l27.securityLevel = 10;
        d27.showDoorStatus();

        // d28
        Door d28 = new Door();
        d28.material = "Soundproof Foam";
        d28.height = 7.0;
        d28.width = 3.0;
        d28.color = "Grey Foam";
        d28.isOpen = false;

        Lock l28 = new Lock();
        d28.lock = l28;
        l28.lockType = "Touch Screen";
        l28.brand = "Lockly";
        l28.isSmartLock = true;
        l28.keyCode = "123-987";
        l28.securityLevel = 9;
        d28.showDoorStatus();

        // d29
        Door d29 = new Door();
        d29.material = "Ancient Cedar";
        d29.height = 12.0;
        d29.width = 8.0;
        d29.color = "Weathered Wood";
        d29.isOpen = false;

        Lock l29 = new Lock();
        d29.lock = l29;
        l29.lockType = "Cross Bar";
        l29.brand = "Medieval";
        l29.isSmartLock = false;
        l29.keyCode = "Manual-Bar";
        l29.securityLevel = 8;
        d29.showDoorStatus();
    }
}