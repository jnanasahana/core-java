class OttExecutor {
    public static void main(String[] args) {
        
        // o1
        OttPlatform o1 = new OttPlatform();
        o1.platformName = "Netflix";
        o1.ownerCompany = "Netflix Inc.";
        o1.totalContentCount = 15000;
        o1.playStoreRating = 4.4;
        o1.hasOriginals = true;

        Subscription s1 = new Subscription();
        o1.subscription = s1;
        s1.planName = "Premium 4K";
        s1.price = 649;
        s1.validityDays = 30;
        s1.resolution = "Ultra HD";
        s1.allowsOfflineDownload = true;
        o1.showPlatformDetails();

        // o2
        OttPlatform o2 = new OttPlatform();
        o2.platformName = "Amazon Prime";
        o2.ownerCompany = "Amazon";
        o2.totalContentCount = 12000;
        o2.playStoreRating = 4.2;
        o2.hasOriginals = true;

        Subscription s2 = new Subscription();
        o2.subscription = s2;
        s2.planName = "Annual Elite";
        s2.price = 1499;
        s2.validityDays = 365;
        s2.resolution = "4K";
        s2.allowsOfflineDownload = true;
        o2.showPlatformDetails();

        // o3
        OttPlatform o3 = new OttPlatform();
        o3.platformName = "Disney+ Hotstar";
        o3.ownerCompany = "Star India";
        o3.totalContentCount = 8000;
        o3.playStoreRating = 4.1;
        o3.hasOriginals = true;

        Subscription s3 = new Subscription();
        o3.subscription = s3;
        s3.planName = "Super";
        s3.price = 899;
        s3.validityDays = 365;
        s3.resolution = "Full HD";
        s3.allowsOfflineDownload = false;
        o3.showPlatformDetails();

        // o4
        OttPlatform o4 = new OttPlatform();
        o4.platformName = "Zee5";
        o4.ownerCompany = "Zee Ent";
        o4.totalContentCount = 5000;
        o4.playStoreRating = 3.9;
        o4.hasOriginals = true;

        Subscription s4 = new Subscription();
        o4.subscription = s4;
        s4.planName = "Basic";
        s4.price = 499;
        s4.validityDays = 180;
        s4.resolution = "720p";
        s4.allowsOfflineDownload = true;
        o4.showPlatformDetails();

        // o5
        OttPlatform o5 = new OttPlatform();
        o5.platformName = "Jio Cinema";
        o5.ownerCompany = "Reliance";
        o5.totalContentCount = 10000;
        o5.playStoreRating = 4.5;
        o5.hasOriginals = true;

        Subscription s5 = new Subscription();
        o5.subscription = s5;
        s5.planName = "Premium Family";
        s5.price = 299;
        s5.validityDays = 30;
        s5.resolution = "4K";
        s5.allowsOfflineDownload = true;
        o5.showPlatformDetails();

        // o6
        OttPlatform o6 = new OttPlatform();
        o6.platformName = "SonyLIV";
        o6.ownerCompany = "Sony Corp";
        o6.totalContentCount = 4500;
        o6.playStoreRating = 4.0;
        o6.hasOriginals = true;

        Subscription s6 = new Subscription();
        o6.subscription = s6;
        s6.planName = "LIV Premium";
        s6.price = 999;
        s6.validityDays = 365;
        s6.resolution = "1080p";
        s6.allowsOfflineDownload = true;
        o6.showPlatformDetails();

        // o7
        OttPlatform o7 = new OttPlatform();
        o7.platformName = "Apple TV+";
        o7.ownerCompany = "Apple";
        o7.totalContentCount = 1000;
        o7.playStoreRating = 4.6;
        o7.hasOriginals = true;

        Subscription s7 = new Subscription();
        o7.subscription = s7;
        s7.planName = "Family Sharing";
        s7.price = 99;
        s7.validityDays = 30;
        s7.resolution = "4K Dolby";
        s7.allowsOfflineDownload = true;
        o7.showPlatformDetails();

        // o8
        OttPlatform o8 = new OttPlatform();
        o8.platformName = "Hulu";
        o8.ownerCompany = "Disney/Comcast";
        o8.totalContentCount = 6000;
        o8.playStoreRating = 3.8;
        o8.hasOriginals = true;

        Subscription s8 = new Subscription();
        o8.subscription = s8;
        s8.planName = "No Ads";
        s8.price = 1200;
        s8.validityDays = 30;
        s8.resolution = "Full HD";
        s8.allowsOfflineDownload = true;
        o8.showPlatformDetails();

        // o9
        OttPlatform o9 = new OttPlatform();
        o9.platformName = "Paramount+";
        o9.ownerCompany = "Paramount Global";
        o9.totalContentCount = 5500;
        o9.playStoreRating = 3.7;
        o9.hasOriginals = true;

        Subscription s9 = new Subscription();
        o9.subscription = s9;
        s9.planName = "Standard";
        s9.price = 500;
        s9.validityDays = 30;
        s9.resolution = "1080p";
        s9.allowsOfflineDownload = false;
        o9.showPlatformDetails();

        // o10
        OttPlatform o10 = new OttPlatform();
        o10.platformName = "Crunchyroll";
        o10.ownerCompany = "Sony";
        o10.totalContentCount = 2000;
        o10.playStoreRating = 4.7;
        o10.hasOriginals = false;

        Subscription s10 = new Subscription();
        o10.subscription = s10;
        s10.planName = "Mega Fan";
        s10.price = 79;
        s10.validityDays = 30;
        s10.resolution = "Full HD";
        s10.allowsOfflineDownload = true;
        o10.showPlatformDetails();

        // o11
        OttPlatform o11 = new OttPlatform();
        o11.platformName = "MUBI";
        o11.ownerCompany = "MUBI Inc";
        o11.totalContentCount = 500;
        o11.playStoreRating = 4.3;
        o11.hasOriginals = false;

        Subscription s11 = new Subscription();
        o11.subscription = s11;
        s11.planName = "Cinema Lover";
        s11.price = 499;
        s11.validityDays = 30;
        s11.resolution = "2K";
        s11.allowsOfflineDownload = true;
        o11.showPlatformDetails();

        // o12
        OttPlatform o12 = new OttPlatform();
        o12.platformName = "Discovery+";
        o12.ownerCompany = "Warner Bros";
        o12.totalContentCount = 3000;
        o12.playStoreRating = 4.1;
        o12.hasOriginals = true;

        Subscription s12 = new Subscription();
        o12.subscription = s12;
        s12.planName = "Documentary Pass";
        s12.price = 399;
        s12.validityDays = 365;
        s12.resolution = "1080p";
        s12.allowsOfflineDownload = true;
        o12.showPlatformDetails();

        // o13
        OttPlatform o13 = new OttPlatform();
        o13.platformName = "Voot";
        o13.ownerCompany = "Viacom18";
        o13.totalContentCount = 7000;
        o13.playStoreRating = 3.6;
        o13.hasOriginals = true;

        Subscription s13 = new Subscription();
        o13.subscription = s13;
        s13.planName = "Select";
        s13.price = 299;
        s13.validityDays = 365;
        s13.resolution = "HD";
        s13.allowsOfflineDownload = true;
        o13.showPlatformDetails();

        // o14
        OttPlatform o14 = new OttPlatform();
        o14.platformName = "HBO Max";
        o14.ownerCompany = "Warner Bros";
        o14.totalContentCount = 9000;
        o14.playStoreRating = 4.3;
        o14.hasOriginals = true;

        Subscription s14 = new Subscription();
        o14.subscription = s14;
        s14.planName = "Ultimate";
        s14.price = 1500;
        s14.validityDays = 30;
        s14.resolution = "4K UHD";
        s14.allowsOfflineDownload = true;
        o14.showPlatformDetails();

        // o15
        OttPlatform o15 = new OttPlatform();
        o15.platformName = "Alt Balaji";
        o15.ownerCompany = "Balaji Telefilms";
        o15.totalContentCount = 1500;
        o15.playStoreRating = 3.4;
        o15.hasOriginals = true;

        Subscription s15 = new Subscription();
        o15.subscription = s15;
        s15.planName = "Standard";
        s15.price = 300;
        s15.validityDays = 90;
        s15.resolution = "720p";
        s15.allowsOfflineDownload = true;
        o15.showPlatformDetails();

        // o16
        OttPlatform o16 = new OttPlatform();
        o16.platformName = "Sun NXT";
        o16.ownerCompany = "Sun Group";
        o16.totalContentCount = 4000;
        o16.playStoreRating = 3.8;
        o16.hasOriginals = false;

        Subscription s16 = new Subscription();
        o16.subscription = s16;
        s16.planName = "South Pro";
        s16.price = 480;
        s16.validityDays = 365;
        s16.resolution = "HD";
        s16.allowsOfflineDownload = true;
        o16.showPlatformDetails();

        // o17
        OttPlatform o17 = new OttPlatform();
        o17.platformName = "Hoichoi";
        o17.ownerCompany = "SVF";
        o17.totalContentCount = 2500;
        o17.playStoreRating = 4.2;
        o17.hasOriginals = true;

        Subscription s17 = new Subscription();
        o17.subscription = s17;
        s17.planName = "Bangla Premium";
        s17.price = 599;
        s17.validityDays = 365;
        s17.resolution = "Full HD";
        s17.allowsOfflineDownload = true;
        o17.showPlatformDetails();

        // o18
        OttPlatform o18 = new OttPlatform();
        o18.platformName = "Aha";
        o18.ownerCompany = "Arha Media";
        o18.totalContentCount = 3200;
        o18.playStoreRating = 4.4;
        o18.hasOriginals = true;

        Subscription s18 = new Subscription();
        o18.subscription = s18;
        s18.planName = "Gold";
        s18.price = 699;
        s18.validityDays = 365;
        s18.resolution = "4K";
        s18.allowsOfflineDownload = true;
        o18.showPlatformDetails();

        // o19
        OttPlatform o19 = new OttPlatform();
        o19.platformName = "Peacock";
        o19.ownerCompany = "NBCUniversal";
        o19.totalContentCount = 6500;
        o19.playStoreRating = 3.5;
        o19.hasOriginals = true;

        Subscription s19 = new Subscription();
        o19.subscription = s19;
        s19.planName = "Premium Plus";
        s19.price = 800;
        s19.validityDays = 30;
        s19.resolution = "Full HD";
        s19.allowsOfflineDownload = true;
        o19.showPlatformDetails();

        // o20
        OttPlatform o20 = new OttPlatform();
        o20.platformName = "Rakuten Viki";
        o20.ownerCompany = "Rakuten";
        o20.totalContentCount = 1200;
        o20.playStoreRating = 4.5;
        o20.hasOriginals = false;

        Subscription s20 = new Subscription();
        o20.subscription = s20;
        s20.planName = "Viki Pass";
        s20.price = 400;
        s20.validityDays = 30;
        s20.resolution = "HD";
        s20.allowsOfflineDownload = true;
        o20.showPlatformDetails();

        // o21
        OttPlatform o21 = new OttPlatform();
        o21.platformName = "BritBox";
        o21.ownerCompany = "BBC/ITV";
        o21.totalContentCount = 2000;
        o21.playStoreRating = 4.0;
        o21.hasOriginals = false;

        Subscription s21 = new Subscription();
        o21.subscription = s21;
        s21.planName = "Monthly";
        s21.price = 550;
        s21.validityDays = 30;
        s21.resolution = "HD";
        s21.allowsOfflineDownload = false;
        o21.showPlatformDetails();

        // o22
        OttPlatform o22 = new OttPlatform();
        o22.platformName = "CuriosityStream";
        o22.ownerCompany = "CuriosityStream Inc";
        o22.totalContentCount = 3500;
        o22.playStoreRating = 4.2;
        o22.hasOriginals = true;

        Subscription s22 = new Subscription();
        o22.subscription = s22;
        s22.planName = "Smart Bundle";
        s22.price = 3000;
        s22.validityDays = 365;
        s22.resolution = "4K";
        s22.allowsOfflineDownload = true;
        o22.showPlatformDetails();

        // o23
        OttPlatform o23 = new OttPlatform();
        o23.platformName = "Tubi";
        o23.ownerCompany = "Fox Corp";
        o23.totalContentCount = 20000;
        o23.playStoreRating = 4.6;
        o23.hasOriginals = false;

        Subscription s23 = new Subscription();
        o23.subscription = s23;
        s23.planName = "Free (Ad Support)";
        s23.price = 0;
        s23.validityDays = 0;
        s23.resolution = "HD";
        s23.allowsOfflineDownload = false;
        o23.showPlatformDetails();

        // o24
        OttPlatform o24 = new OttPlatform();
        o24.platformName = "Pluto TV";
        o24.ownerCompany = "Paramount";
        o24.totalContentCount = 15000;
        o24.playStoreRating = 4.3;
        o24.hasOriginals = false;

        Subscription s24 = new Subscription();
        o24.subscription = s24;
        s24.planName = "Free Access";
        s24.price = 0;
        s24.validityDays = 0;
        s24.resolution = "720p";
        s24.allowsOfflineDownload = false;
        o24.showPlatformDetails();

        // o25
        OttPlatform o25 = new OttPlatform();
        o25.platformName = "Kanopy";
        o25.ownerCompany = "OverDrive";
        o25.totalContentCount = 30000;
        o25.playStoreRating = 4.4;
        o25.hasOriginals = false;

        Subscription s25 = new Subscription();
        o25.subscription = s25;
        s25.planName = "Library Connect";
        s25.price = 0;
        s25.validityDays = 30;
        s25.resolution = "HD";
        s25.allowsOfflineDownload = false;
        o25.showPlatformDetails();

        // o26
        OttPlatform o26 = new OttPlatform();
        o26.platformName = "Shahid";
        o26.ownerCompany = "MBC Group";
        o26.totalContentCount = 10000;
        o26.playStoreRating = 4.1;
        o26.hasOriginals = true;

        Subscription s26 = new Subscription();
        o26.subscription = s26;
        s26.planName = "VIP";
        s26.price = 700;
        s26.validityDays = 30;
        s26.resolution = "4K";
        s26.allowsOfflineDownload = true;
        o26.showPlatformDetails();

        // o27
        OttPlatform o27 = new OttPlatform();
        o27.platformName = "iQIYI";
        o27.ownerCompany = "Baidu";
        o27.totalContentCount = 6000;
        o27.playStoreRating = 4.5;
        o27.hasOriginals = true;

        Subscription s27 = new Subscription();
        o27.subscription = s27;
        s27.planName = "VIP Standard";
        s27.price = 350;
        s27.validityDays = 30;
        s27.resolution = "1080p";
        s27.allowsOfflineDownload = true;
        o27.showPlatformDetails();

        // o28
        OttPlatform o28 = new OttPlatform();
        o28.platformName = "YouTube Premium";
        o28.ownerCompany = "Google";
        o28.totalContentCount = 1000000;
        o28.playStoreRating = 4.7;
        o28.hasOriginals = true;

        Subscription s28 = new Subscription();
        o28.subscription = s28;
        s28.planName = "Student";
        s28.price = 79;
        s28.validityDays = 30;
        s28.resolution = "8K Supported";
        s28.allowsOfflineDownload = true;
        o28.showPlatformDetails();

        // o29
        OttPlatform o29 = new OttPlatform();
        o29.platformName = "Apple Music";
        o29.ownerCompany = "Apple";
        o29.totalContentCount = 100000;
        o29.playStoreRating = 4.2;
        o29.hasOriginals = false;

        Subscription s29 = new Subscription();
        o29.subscription = s29;
        s29.planName = "Individual";
        s29.price = 99;
        s29.validityDays = 30;
        s29.resolution = "Lossless Audio";
        s29.allowsOfflineDownload = true;
        o29.showPlatformDetails();
    }
}