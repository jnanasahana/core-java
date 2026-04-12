class FreelancerExecutor {
    public static void main(String[] args) {
        
        // fr1
        Freelancer fr1 = new Freelancer();
        fr1.freelancerName = "Alice Morgan";
        fr1.skillSet = "Java Backend";
        fr1.hourlyRate = 50.0;
        fr1.projectsCompleted = 45;
        fr1.isAvailable = false;

        Client c1 = new Client();
        fr1.client = c1;
        c1.clientName = "John Smith";
        c1.companyName = "TechNova";
        c1.industry = "Software";
        c1.country = "USA";
        c1.contactEmail = "john@technova.com";
        fr1.showFreelancerDetails();

        // fr2
        Freelancer fr2 = new Freelancer();
        fr2.freelancerName = "Bob Wilson";
        fr2.skillSet = "UI/UX Design";
        fr2.hourlyRate = 65.0;
        fr2.projectsCompleted = 30;
        fr2.isAvailable = true;

        Client c2 = new Client();
        fr2.client = c2;
        c2.clientName = "Sara Lee";
        c2.companyName = "CreativeFlow";
        c2.industry = "Design";
        c2.country = "Canada";
        c2.contactEmail = "sara@creative.ca";
        fr2.showFreelancerDetails();

        // fr3
        Freelancer fr3 = new Freelancer();
        fr3.freelancerName = "Charlie Root";
        fr3.skillSet = "Python Data Science";
        fr3.hourlyRate = 80.0;
        fr3.projectsCompleted = 15;
        fr3.isAvailable = false;

        Client c3 = new Client();
        fr3.client = c3;
        c3.clientName = "Mark Cuban";
        c3.companyName = "DataX";
        c3.industry = "Analytics";
        c3.country = "USA";
        c3.contactEmail = "mark@datax.com";
        fr3.showFreelancerDetails();

        // fr4
        Freelancer fr4 = new Freelancer();
        fr4.freelancerName = "Diana Prince";
        fr4.skillSet = "Copywriting";
        fr4.hourlyRate = 40.0;
        fr4.projectsCompleted = 100;
        fr4.isAvailable = true;

        Client c4 = new Client();
        fr4.client = c4;
        c4.clientName = "Bruce Wayne";
        c4.companyName = "Wayne Ent";
        c4.industry = "Media";
        c4.country = "USA";
        c4.contactEmail = "bruce@wayne.com";
        fr4.showFreelancerDetails();

        // fr5
        Freelancer fr5 = new Freelancer();
        fr5.freelancerName = "Ethan Hunt";
        fr5.skillSet = "Cyber Security";
        fr5.hourlyRate = 120.0;
        fr5.projectsCompleted = 20;
        fr5.isAvailable = false;

        Client c5 = new Client();
        fr5.client = c5;
        c5.clientName = "Luther S";
        c5.companyName = "IMF Corp";
        c5.industry = "Security";
        c5.country = "UK";
        c5.contactEmail = "luther@imf.org";
        fr5.showFreelancerDetails();

        // fr6
        Freelancer fr6 = new Freelancer();
        fr6.freelancerName = "Fiona Gallagher";
        fr6.skillSet = "Social Media Mgmt";
        fr6.hourlyRate = 35.0;
        fr6.projectsCompleted = 55;
        fr6.isAvailable = true;

        Client c6 = new Client();
        fr6.client = c6;
        c6.clientName = "Frank G";
        c6.companyName = "Gallagher Hub";
        c6.industry = "Marketing";
        c6.country = "USA";
        c6.contactEmail = "frank@hub.com";
        fr6.showFreelancerDetails();

        // fr7
        Freelancer fr7 = new Freelancer();
        fr7.freelancerName = "George Miller";
        fr7.skillSet = "Video Editing";
        fr7.hourlyRate = 55.0;
        fr7.projectsCompleted = 40;
        fr7.isAvailable = false;

        Client c7 = new Client();
        fr7.client = c7;
        c7.clientName = "Max Rock";
        c7.companyName = "Fury Road Prod";
        c7.industry = "Film";
        c7.country = "Australia";
        c7.contactEmail = "max@fury.au";
        fr7.showFreelancerDetails();

        // fr8
        Freelancer fr8 = new Freelancer();
        fr8.freelancerName = "Hannah Abbott";
        fr8.skillSet = "SEO Expert";
        fr8.hourlyRate = 45.0;
        fr8.projectsCompleted = 70;
        fr8.isAvailable = true;

        Client c8 = new Client();
        fr8.client = c8;
        c8.clientName = "Neville L";
        c8.companyName = "Herbology Inc";
        c8.industry = "Agriculture";
        c8.country = "UK";
        c8.contactEmail = "nev@herb.co.uk";
        fr8.showFreelancerDetails();

        // fr9
        Freelancer fr9 = new Freelancer();
        fr9.freelancerName = "Ian Somerhalder";
        fr9.skillSet = "Mobile App Dev";
        fr9.hourlyRate = 95.0;
        fr9.projectsCompleted = 12;
        fr9.isAvailable = false;

        Client c9 = new Client();
        fr9.client = c9;
        c9.clientName = "Stefan S";
        c9.companyName = "Mystic Falls";
        c9.industry = "Hospitality";
        c9.country = "USA";
        c9.contactEmail = "stef@mystic.com";
        fr9.showFreelancerDetails();

        // fr10
        Freelancer fr10 = new Freelancer();
        fr10.freelancerName = "Jane Doe";
        fr10.skillSet = "Virtual Assistant";
        fr10.hourlyRate = 25.0;
        fr10.projectsCompleted = 150;
        fr10.isAvailable = true;

        Client c10 = new Client();
        fr10.client = c10;
        c10.clientName = "Richard R";
        c10.companyName = "Global Logistics";
        c10.industry = "Shipping";
        c10.country = "Germany";
        c10.contactEmail = "rr@logistics.de";
        fr10.showFreelancerDetails();

        // fr11
        Freelancer fr11 = new Freelancer();
        fr11.freelancerName = "Kevin Hart";
        fr11.skillSet = "Content Strategy";
        fr11.hourlyRate = 110.0;
        fr11.projectsCompleted = 25;
        fr11.isAvailable = false;

        Client c11 = new Client();
        fr11.client = c11;
        c11.clientName = "Dwayne J";
        c11.companyName = "Seven Bucks";
        c11.industry = "Entertainment";
        c11.country = "USA";
        c11.contactEmail = "dj@sevenbucks.com";
        fr11.showFreelancerDetails();

        // fr12
        Freelancer fr12 = new Freelancer();
        fr12.freelancerName = "Laura Palmer";
        fr12.skillSet = "Graphic Design";
        fr12.hourlyRate = 50.0;
        fr12.projectsCompleted = 38;
        fr12.isAvailable = true;

        Client c12 = new Client();
        fr12.client = c12;
        c12.clientName = "Dale Cooper";
        c12.companyName = "Twin Peaks IT";
        c12.industry = "Tech";
        c12.country = "USA";
        c12.contactEmail = "dale@tp.com";
        fr12.showFreelancerDetails();

        // fr13
        Freelancer fr13 = new Freelancer();
        fr13.freelancerName = "Michael Scott";
        fr13.skillSet = "Sales Consultant";
        fr13.hourlyRate = 15.0;
        fr13.projectsCompleted = 5;
        fr13.isAvailable = false;

        Client c13 = new Client();
        fr13.client = c13;
        c13.clientName = "Jan Levinson";
        c13.companyName = "Dunder Mifflin";
        c13.industry = "Paper";
        c13.country = "USA";
        c13.contactEmail = "jan@dm.com";
        fr13.showFreelancerDetails();

        // fr14
        Freelancer fr14 = new Freelancer();
        fr14.freelancerName = "Nancy Drew";
        fr14.skillSet = "Market Research";
        fr14.hourlyRate = 45.0;
        fr14.projectsCompleted = 60;
        fr14.isAvailable = true;

        Client c14 = new Client();
        fr14.client = c14;
        c14.clientName = "Ned Nick";
        c14.companyName = "Mystery Solved";
        c14.industry = "Consulting";
        c14.country = "USA";
        c14.contactEmail = "ned@mystery.com";
        fr14.showFreelancerDetails();

        // fr15
        Freelancer fr15 = new Freelancer();
        fr15.freelancerName = "Oscar Isaac";
        fr15.skillSet = "Voice Over";
        fr15.hourlyRate = 150.0;
        fr15.projectsCompleted = 200;
        fr15.isAvailable = false;

        Client c15 = new Client();
        fr15.client = c15;
        c15.clientName = "Poe D";
        c15.companyName = "Resistance Studio";
        c15.industry = "Sound";
        c15.country = "France";
        c15.contactEmail = "poe@resistance.fr";
        fr15.showFreelancerDetails();

        // fr16
        Freelancer fr16 = new Freelancer();
        fr16.freelancerName = "Peter Parker";
        fr16.skillSet = "Photography";
        fr16.hourlyRate = 30.0;
        fr16.projectsCompleted = 80;
        fr16.isAvailable = true;

        Client c16 = new Client();
        fr16.client = c16;
        c16.clientName = "J. Jonah Jameson";
        c16.companyName = "Daily Bugle";
        c16.industry = "News";
        c16.country = "USA";
        c16.contactEmail = "jjj@bugle.com";
        fr16.showFreelancerDetails();

        // fr17
        Freelancer fr17 = new Freelancer();
        fr17.freelancerName = "Quinn Fabray";
        fr17.skillSet = "Proofreading";
        fr17.hourlyRate = 20.0;
        fr17.projectsCompleted = 45;
        fr17.isAvailable = false;

        Client c17 = new Client();
        fr17.client = c17;
        c17.clientName = "Rachel Berry";
        c17.companyName = "Broadway Bound";
        c17.industry = "Education";
        c17.country = "USA";
        c17.contactEmail = "rachel@bb.com";
        fr17.showFreelancerDetails();

        // fr18
        Freelancer fr18 = new Freelancer();
        fr18.freelancerName = "Riley Reid";
        fr18.skillSet = "Brand Ambassdor";
        fr18.hourlyRate = 200.0;
        fr18.projectsCompleted = 300;
        fr18.isAvailable = true;

        Client c18 = new Client();
        fr18.client = c18;
        c18.clientName = "Seth G";
        c18.companyName = "Lifestyle Co";
        c18.industry = "Fashion";
        c18.country = "USA";
        c18.contactEmail = "seth@lifestyle.com";
        fr18.showFreelancerDetails();

        // fr19
        Freelancer fr19 = new Freelancer();
        fr19.freelancerName = "Steve Rogers";
        fr19.skillSet = "Strategy Planning";
        fr19.hourlyRate = 100.0;
        fr19.projectsCompleted = 75;
        fr19.isAvailable = false;

        Client c19 = new Client();
        fr19.client = c19;
        c19.clientName = "Nick Fury";
        c19.companyName = "SHIELD";
        c19.industry = "Govt";
        c19.country = "USA";
        c19.contactEmail = "nick@shield.gov";
        fr19.showFreelancerDetails();

        // fr20
        Freelancer fr20 = new Freelancer();
        fr20.freelancerName = "Tony Stark";
        fr20.skillSet = "Hardware Engineering";
        fr20.hourlyRate = 500.0;
        fr20.projectsCompleted = 10;
        fr20.isAvailable = true;

        Client c20 = new Client();
        fr20.client = c20;
        c20.clientName = "Pepper Potts";
        c20.companyName = "Stark Industries";
        c20.industry = "Defense";
        c20.country = "USA";
        c20.contactEmail = "pepper@stark.com";
        fr20.showFreelancerDetails();

        // fr21
        Freelancer fr21 = new Freelancer();
        fr21.freelancerName = "Ursula Corbero";
        fr21.skillSet = "Spanish Translation";
        fr21.hourlyRate = 40.0;
        fr21.projectsCompleted = 50;
        fr21.isAvailable = false;

        Client c21 = new Client();
        fr21.client = c21;
        c21.clientName = "Sergio M";
        c21.companyName = "Mint Royal";
        c21.industry = "Finance";
        c21.country = "Spain";
        c21.contactEmail = "sergio@mint.es";
        fr21.showFreelancerDetails();

        // fr22
        Freelancer fr22 = new Freelancer();
        fr22.freelancerName = "Victor Stone";
        fr22.skillSet = "Cloud Architect";
        fr22.hourlyRate = 150.0;
        fr22.projectsCompleted = 18;
        fr22.isAvailable = true;

        Client c22 = new Client();
        fr22.client = c22;
        c22.clientName = "Silas S";
        c22.companyName = "STAR Labs";
        c22.industry = "Science";
        c22.country = "USA";
        c22.contactEmail = "silas@star.com";
        fr22.showFreelancerDetails();

        // fr23
        Freelancer fr23 = new Freelancer();
        fr23.freelancerName = "Wanda Maximoff";
        fr23.skillSet = "Reality Design";
        fr23.hourlyRate = 300.0;
        fr23.projectsCompleted = 3;
        fr23.isAvailable = false;

        Client c23 = new Client();
        fr23.client = c23;
        c23.clientName = "Agatha H";
        c23.companyName = "Westview Dev";
        c23.industry = "Real Estate";
        c23.country = "USA";
        c23.contactEmail = "agatha@westview.com";
        fr23.showFreelancerDetails();

        // fr24
        Freelancer fr24 = new Freelancer();
        fr24.freelancerName = "Xavier Renegade";
        fr24.skillSet = "Philosophical Counseling";
        fr24.hourlyRate = 10.0;
        fr24.projectsCompleted = 500;
        fr24.isAvailable = true;

        Client c24 = new Client();
        fr24.client = c24;
        c24.clientName = "Punit G";
        c24.companyName = "Abstract Thought";
        c24.industry = "Wellness";
        c24.country = "India";
        c24.contactEmail = "punit@thought.in";
        fr24.showFreelancerDetails();

        // fr25
        Freelancer fr25 = new Freelancer();
        fr25.freelancerName = "Yara Greyjoy";
        fr25.skillSet = "Logistics Management";
        fr25.hourlyRate = 70.0;
        fr25.projectsCompleted = 22;
        fr25.isAvailable = false;

        Client c25 = new Client();
        fr25.client = c25;
        c25.clientName = "Daenerys T";
        c25.companyName = "Dragon Airways";
        c25.industry = "Aviation";
        c25.country = "Greece";
        c25.contactEmail = "dany@dragon.gr";
        fr25.showFreelancerDetails();

        // fr26
        Freelancer fr26 = new Freelancer();
        fr26.freelancerName = "Zayn Malik";
        fr26.skillSet = "Music Composition";
        fr26.hourlyRate = 250.0;
        fr26.projectsCompleted = 14;
        fr26.isAvailable = true;

        Client c26 = new Client();
        fr26.client = c26;
        c26.clientName = "Gigi Hadid";
        c26.companyName = "Vogue Records";
        c26.industry = "Music";
        c26.country = "Italy";
        c26.contactEmail = "gigi@vogue.it";
        fr26.showFreelancerDetails();

        // fr27
        Freelancer fr27 = new Freelancer();
        fr27.freelancerName = "Aria Stark";
        fr27.skillSet = "QA Testing";
        fr27.hourlyRate = 55.0;
        fr27.projectsCompleted = 100;
        fr27.isAvailable = false;

        Client c27 = new Client();
        fr27.client = c27;
        c27.clientName = "Sansa S";
        c27.companyName = "Winterfell IT";
        c27.industry = "Tech";
        c27.country = "Norway";
        c27.contactEmail = "sansa@winter.no";
        fr27.showFreelancerDetails();

        // fr28
        Freelancer fr28 = new Freelancer();
        fr28.freelancerName = "Barry Allen";
        fr28.skillSet = "Fast Delivery Service";
        fr28.hourlyRate = 15.0;
        fr28.projectsCompleted = 1000;
        fr28.isAvailable = true;

        Client c28 = new Client();
        fr28.client = c28;
        c28.clientName = "Iris West";
        c28.companyName = "Central City Press";
        c28.industry = "Media";
        c28.country = "USA";
        c28.contactEmail = "iris@ccp.com";
        fr28.showFreelancerDetails();

        // fr29
        Freelancer fr29 = new Freelancer();
        fr29.freelancerName = "Clarke Griffin";
        fr29.skillSet = "Crisis Management";
        fr29.hourlyRate = 180.0;
        fr29.projectsCompleted = 12;
        fr29.isAvailable = false;

        Client c29 = new Client();
        fr29.client = c29;
        c29.clientName = "Bellamy B";
        c29.companyName = "The 100 Foundation";
        c29.industry = "Non-Profit";
        c29.country = "Space";
        c29.contactEmail = "bell@100.org";
        fr29.showFreelancerDetails();
    }
}