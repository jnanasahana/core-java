class RestaurantExecutor {
    public static void main(String[] args) {
        
        // res1
        Restaurant res1 = new Restaurant();
        res1.restaurantName = "The Taj Gateway";
        res1.cuisineType = "Multi-cuisine";
        res1.seatingCapacity = 120;
        res1.averageRating = 4.8;
        res1.servesAlcohol = true;

        Chef ch1 = new Chef();
        res1.chef = ch1;
        ch1.chefName = "Vikas Khanna";
        ch1.specialization = "Indian Modern";
        ch1.yearsOfExperience = 25;
        ch1.qualification = "Culinary Institute";
        ch1.annualSalary = 5000000;
        res1.showRestaurantDetails();

        // res2
        Restaurant res2 = new Restaurant();
        res2.restaurantName = "Toscano";
        res2.cuisineType = "Italian";
        res2.seatingCapacity = 60;
        res2.averageRating = 4.5;
        res2.servesAlcohol = true;

        Chef ch2 = new Chef();
        res2.chef = ch2;
        ch2.chefName = "Antonio M";
        ch2.specialization = "Pasta & Wine";
        ch2.yearsOfExperience = 15;
        ch2.qualification = "Italian Chef School";
        ch2.annualSalary = 3500000;
        res2.showRestaurantDetails();

        // res3
        Restaurant res3 = new Restaurant();
        res3.restaurantName = "MTR (Mavalli Tiffin Room)";
        res3.cuisineType = "South Indian";
        res3.seatingCapacity = 200;
        res3.averageRating = 4.9;
        res3.servesAlcohol = false;

        Chef ch3 = new Chef();
        res3.chef = ch3;
        ch3.chefName = "Ramaiah S";
        ch3.specialization = "Traditional Brahmin";
        ch3.yearsOfExperience = 40;
        ch3.qualification = "Ancestral Heritage";
        ch3.annualSalary = 1200000;
        res3.showRestaurantDetails();

        // res4
        Restaurant res4 = new Restaurant();
        res4.restaurantName = "Barbeque Nation";
        res4.cuisineType = "Grill/Buffet";
        res4.seatingCapacity = 150;
        res4.averageRating = 4.2;
        res4.servesAlcohol = true;

        Chef ch4 = new Chef();
        res4.chef = ch4;
        ch4.chefName = "Sandeep G";
        ch4.specialization = "Tandoor & Grill";
        ch4.yearsOfExperience = 12;
        ch4.qualification = "IHM Lucknow";
        ch4.annualSalary = 2000000;
        res4.showRestaurantDetails();

        // res5
        Restaurant res5 = new Restaurant();
        res5.restaurantName = "Chutney Chang";
        res5.cuisineType = "Chinese";
        res5.seatingCapacity = 100;
        res5.averageRating = 4.1;
        res5.servesAlcohol = false;

        Chef ch5 = new Chef();
        res5.chef = ch5;
        ch5.chefName = "Lin Wang";
        ch5.specialization = "Cantonese";
        ch5.yearsOfExperience = 18;
        ch5.qualification = "Beijing Arts";
        ch5.annualSalary = 4000000;
        res5.showRestaurantDetails();

        // res6
        Restaurant res6 = new Restaurant();
        res6.restaurantName = "Empire Restaurant";
        res6.cuisineType = "Non-Veg/Mughlai";
        res6.seatingCapacity = 300;
        res6.averageRating = 4.3;
        res6.servesAlcohol = false;

        Chef ch6 = new Chef();
        res6.chef = ch6;
        ch6.chefName = "Mohammed F";
        ch6.specialization = "Biryani Special";
        ch6.yearsOfExperience = 20;
        ch6.qualification = "Craft Certificate";
        ch6.annualSalary = 1500000;
        res6.showRestaurantDetails();

        // res7
        Restaurant res7 = new Restaurant();
        res7.restaurantName = "Shiro";
        res7.cuisineType = "Japanese";
        res7.seatingCapacity = 80;
        res7.averageRating = 4.6;
        res7.servesAlcohol = true;

        Chef ch7 = new Chef();
        res7.chef = ch7;
        ch7.chefName = "Kenji Suzuki";
        ch7.specialization = "Sushi & Teppanyaki";
        ch7.yearsOfExperience = 22;
        ch7.qualification = "Tokyo Culinary";
        ch7.annualSalary = 6000000;
        res7.showRestaurantDetails();

        // res8
        Restaurant res8 = new Restaurant();
        res8.restaurantName = "Paradise Biryani";
        res8.cuisineType = "Hyderabadi";
        res8.seatingCapacity = 250;
        res8.averageRating = 4.4;
        res8.servesAlcohol = false;

        Chef ch8 = new Chef();
        res8.chef = ch8;
        ch8.chefName = "Ahmed Ali";
        ch8.specialization = "Hyderabadi Dum Biryani";
        ch8.yearsOfExperience = 30;
        ch8.qualification = "IHM Hyderabad";
        ch8.annualSalary = 2500000;
        res8.showRestaurantDetails();

        // res9
        Restaurant res9 = new Restaurant();
        res9.restaurantName = "Pecos";
        res9.cuisineType = "Pub Food";
        res9.seatingCapacity = 40;
        res9.averageRating = 4.0;
        res9.servesAlcohol = true;

        Chef ch9 = new Chef();
        res9.chef = ch9;
        ch9.chefName = "Neville D";
        ch9.specialization = "Bar Snacks/Western";
        ch9.yearsOfExperience = 8;
        ch9.qualification = "Hotel Mgmt";
        ch9.annualSalary = 900000;
        res9.showRestaurantDetails();

        // res10
        Restaurant res10 = new Restaurant();
        res10.restaurantName = "Vidyarthi Bhavan";
        res10.cuisineType = "Karnataka Tiffins";
        res10.seatingCapacity = 50;
        res10.averageRating = 4.9;
        res10.servesAlcohol = false;

        Chef ch10 = new Chef();
        res10.chef = ch10;
        ch10.chefName = "Subramanya K";
        ch10.specialization = "Masala Dosa";
        ch10.yearsOfExperience = 35;
        ch10.qualification = "Internal Training";
        ch10.annualSalary = 1000000;
        res10.showRestaurantDetails();

        // res11
        Restaurant res11 = new Restaurant();
        res11.restaurantName = "Mainland China";
        res11.cuisineType = "Fine Dine Chinese";
        res11.seatingCapacity = 110;
        res11.averageRating = 4.2;
        res11.servesAlcohol = true;

        Chef ch11 = new Chef();
        res11.chef = ch11;
        ch11.chefName = "Anish Deb";
        ch11.specialization = "Pan-Asian";
        ch11.yearsOfExperience = 14;
        ch11.qualification = "MBA Hospitality";
        ch11.annualSalary = 2800000;
        res11.showRestaurantDetails();

        // res12
        Restaurant res12 = new Restaurant();
        res12.restaurantName = "Nagarjuna";
        res12.cuisineType = "Andhra Spice";
        res12.seatingCapacity = 90;
        res12.averageRating = 4.7;
        res12.servesAlcohol = false;

        Chef ch12 = new Chef();
        res12.chef = ch12;
        ch12.chefName = "Prasad Rao";
        ch12.specialization = "Spicy Andhra Curries";
        ch12.yearsOfExperience = 19;
        ch12.qualification = "Culinary School";
        ch12.annualSalary = 1800000;
        res12.showRestaurantDetails();

        // res13
        Restaurant res13 = new Restaurant();
        res13.restaurantName = "Olive Bar & Kitchen";
        res13.cuisineType = "Mediterranean";
        res13.seatingCapacity = 75;
        res13.averageRating = 4.8;
        res13.servesAlcohol = true;

        Chef ch13 = new Chef();
        res13.chef = ch13;
        ch13.chefName = "Manu Chandra";
        ch13.specialization = "European Fusion";
        ch13.yearsOfExperience = 21;
        ch13.qualification = "CIA New York";
        ch13.annualSalary = 7500000;
        res13.showRestaurantDetails();

        // res14
        Restaurant res14 = new Restaurant();
        res14.restaurantName = "CTR (Shri Sagar)";
        res14.cuisineType = "Tiffins";
        res14.seatingCapacity = 45;
        res14.averageRating = 4.8;
        res14.servesAlcohol = false;

        Chef ch14 = new Chef();
        res14.chef = ch14;
        ch14.chefName = "Raghavendra";
        ch14.specialization = "Benne Masala Dosa";
        ch14.yearsOfExperience = 28;
        ch14.qualification = "Siddhaganga Institute";
        ch14.annualSalary = 950000;
        res14.showRestaurantDetails();

        // res15
        Restaurant res15 = new Restaurant();
        res15.restaurantName = "Sunny's";
        res15.cuisineType = "Continental";
        res15.seatingCapacity = 80;
        res15.averageRating = 4.5;
        res15.servesAlcohol = true;

        Chef ch15 = new Chef();
        res15.chef = ch15;
        ch15.chefName = "Arjun Sani";
        ch15.specialization = "French/English";
        ch15.yearsOfExperience = 24;
        ch15.qualification = "Global School";
        ch15.annualSalary = 4500000;
        res15.showRestaurantDetails();

        // res16
        Restaurant res16 = new Restaurant();
        res16.restaurantName = "Fogo de Chão";
        res16.cuisineType = "Brazilian Steakhouse";
        res16.seatingCapacity = 140;
        res16.averageRating = 4.7;
        res16.servesAlcohol = true;

        Chef ch16 = new Chef();
        res16.chef = ch16;
        ch16.chefName = "Carlos R";
        ch16.specialization = "Churrasco";
        ch16.yearsOfExperience = 17;
        ch16.qualification = "Sao Paulo Arts";
        ch16.annualSalary = 5200000;
        res16.showRestaurantDetails();

        // res17
        Restaurant res17 = new Restaurant();
        res17.restaurantName = "Bawarchi";
        res17.cuisineType = "Biryani/Kebabs";
        res17.seatingCapacity = 200;
        res17.averageRating = 4.4;
        res17.servesAlcohol = false;

        Chef ch17 = new Chef();
        res17.chef = ch17;
        ch17.chefName = "Irshad Khan";
        ch17.specialization = "Lucknowi Mughlai";
        ch17.yearsOfExperience = 13;
        ch17.qualification = "Diplomacy Food";
        ch17.annualSalary = 1400000;
        res17.showRestaurantDetails();

        // res18
        Restaurant res18 = new Restaurant();
        res18.restaurantName = "Hard Rock Cafe";
        res18.cuisineType = "American";
        res18.seatingCapacity = 250;
        res18.averageRating = 4.3;
        res18.servesAlcohol = true;

        Chef ch18 = new Chef();
        res18.chef = ch18;
        ch18.chefName = "Jason Todd";
        ch18.specialization = "Burgers & Tex-Mex";
        ch18.yearsOfExperience = 11;
        ch18.qualification = "HRC University";
        ch18.annualSalary = 3100000;
        res18.showRestaurantDetails();

        // res19
        Restaurant res19 = new Restaurant();
        res19.restaurantName = "O.G. Variar & Sons";
        res19.cuisineType = "Bakery/Snacks";
        res19.seatingCapacity = 10;
        res19.averageRating = 4.9;
        res19.servesAlcohol = false;

        Chef ch19 = new Chef();
        res19.chef = ch19;
        ch19.chefName = "Variar S";
        ch19.specialization = "Baking/Confectionery";
        ch19.yearsOfExperience = 50;
        ch19.qualification = "Traditional Bakery";
        ch19.annualSalary = 2000000;
        res19.showRestaurantDetails();

        // res20
        Restaurant res20 = new Restaurant();
        res20.restaurantName = "Mamagoto";
        res20.cuisineType = "Pan-Asian";
        res20.seatingCapacity = 70;
        res20.averageRating = 4.4;
        res20.servesAlcohol = true;

        Chef ch20 = new Chef();
        res20.chef = ch20;
        ch20.chefName = "Ritu Dalmia";
        ch20.specialization = "Asian Fusion";
        ch20.yearsOfExperience = 22;
        ch20.qualification = "Self Taught/Pro";
        ch20.annualSalary = 6800000;
        res20.showRestaurantDetails();

        // res21
        Restaurant res21 = new Restaurant();
        res21.restaurantName = "Windmills Craftworks";
        res21.cuisineType = "Jazz/Continental";
        res21.seatingCapacity = 180;
        res21.averageRating = 4.7;
        res21.servesAlcohol = true;

        Chef ch21 = new Chef();
        res21.chef = ch21;
        ch21.chefName = "Ajay N";
        ch21.specialization = "Craft Brew/Western";
        ch21.yearsOfExperience = 16;
        ch21.qualification = "London Food School";
        ch21.annualSalary = 5500000;
        res21.showRestaurantDetails();

        // res22
        Restaurant res22 = new Restaurant();
        res22.restaurantName = "Karavalli";
        res22.cuisineType = "Coastal Karnataka";
        res22.seatingCapacity = 85;
        res22.averageRating = 4.8;
        res22.servesAlcohol = true;

        Chef ch22 = new Chef();
        res22.chef = ch22;
        ch22.chefName = "Naren Thimmaiah";
        ch22.specialization = "Seafood/Konkan";
        ch22.yearsOfExperience = 32;
        ch22.qualification = "IHMA";
        ch22.annualSalary = 6200000;
        res22.showRestaurantDetails();

        // res23
        Restaurant res23 = new Restaurant();
        res23.restaurantName = "Leon Grill";
        res23.cuisineType = "Healthy Grill";
        res23.seatingCapacity = 40;
        res23.averageRating = 4.0;
        res23.servesAlcohol = false;

        Chef ch23 = new Chef();
        res23.chef = ch23;
        ch23.chefName = "Harsha V";
        ch23.specialization = "Fast Casual Grill";
        ch23.yearsOfExperience = 5;
        ch23.qualification = "Diplomacy";
        ch23.annualSalary = 800000;
        res23.showRestaurantDetails();

        // res24
        Restaurant res24 = new Restaurant();
        res24.restaurantName = "Social";
        res24.cuisineType = "Contemporary/Fusion";
        res24.seatingCapacity = 220;
        res24.averageRating = 4.5;
        res24.servesAlcohol = true;

        Chef ch24 = new Chef();
        res24.chef = ch24;
        ch24.chefName = "Gresham F";
        ch24.specialization = "Experimental";
        ch24.yearsOfExperience = 15;
        ch24.qualification = "Culinary Arts";
        ch24.annualSalary = 4800000;
        res24.showRestaurantDetails();

        // res25
        Restaurant res25 = new Restaurant();
        res25.restaurantName = "Airlines Hotel";
        res25.cuisineType = "Open-air Tiffins";
        res25.seatingCapacity = 100;
        res25.averageRating = 4.2;
        res25.servesAlcohol = false;

        Chef ch25 = new Chef();
        res25.chef = ch25;
        ch25.chefName = "Shekar J";
        ch25.specialization = "Filter Coffee/Idli";
        ch25.yearsOfExperience = 38;
        ch25.qualification = "Native Expertise";
        ch25.annualSalary = 750000;
        res25.showRestaurantDetails();

        // res26
        Restaurant res26 = new Restaurant();
        res26.restaurantName = "Big Brewsky";
        res26.cuisineType = "Global Brewpub";
        res26.seatingCapacity = 400;
        res26.averageRating = 4.6;
        res26.servesAlcohol = true;

        Chef ch26 = new Chef();
        res26.chef = ch26;
        ch26.chefName = "Sabyasachi G";
        ch26.specialization = "Modern Global";
        ch26.yearsOfExperience = 26;
        ch26.qualification = "French Institute";
        ch26.annualSalary = 8000000;
        res26.showRestaurantDetails();

        // res27
        Restaurant res27 = new Restaurant();
        res27.restaurantName = "Dum Pukht";
        res27.cuisineType = "Awadhi";
        res27.seatingCapacity = 60;
        res27.averageRating = 4.9;
        res27.servesAlcohol = true;

        Chef ch27 = new Chef();
        res27.chef = ch27;
        ch27.chefName = "Imtiaz Q";
        ch27.specialization = "Slow Cooking/Dum";
        ch27.yearsOfExperience = 55;
        ch27.qualification = "Legendary Heritage";
        ch27.annualSalary = 10000000;
        res27.showRestaurantDetails();

        // res28
        Restaurant res28 = new Restaurant();
        res28.restaurantName = "Smoke House Deli";
        res28.cuisineType = "European Deli";
        res28.seatingCapacity = 55;
        res28.averageRating = 4.3;
        res28.servesAlcohol = true;

        Chef ch28 = new Chef();
        res28.chef = ch28;
        ch28.chefName = "Shamsul W";
        ch28.specialization = "Gourmet Deli";
        ch28.yearsOfExperience = 12;
        ch28.qualification = "Advanced Culinary";
        ch28.annualSalary = 3200000;
        res28.showRestaurantDetails();

        // res29
        Restaurant res29 = new Restaurant();
        res29.restaurantName = "Glen's Bakehouse";
        res29.cuisineType = "Bakes & Pasta";
        res29.seatingCapacity = 35;
        res29.averageRating = 4.4;
        res29.servesAlcohol = false;

        Chef ch29 = new Chef();
        res29.chef = ch29;
        ch29.chefName = "Glen W";
        ch29.specialization = "Desserts/Pizza";
        ch29.yearsOfExperience = 10;
        ch29.qualification = "Self Owned";
        ch29.annualSalary = 2400000;
        res29.showRestaurantDetails();
    }
}