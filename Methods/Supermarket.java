public class Supermarket {

    public static String[] searchBranchByProduct(String ProductNames) {

        // 1. Milk
        if (ProductNames.equals("Milk")) {
            String brands[] = {"Amul", "Mother Dairy", "Nandini", "Britannia", "Hatsun", "Aavin", "Gokul",
			"Parag", "Milky Mist", "Urban Basket", "Daily Fresh", "Royal Choice", "Organic Valley", "Vedaka", 
			"Milk Magic", "Farm Fresh", "True Elements", "Nutri Milk", "Golden Harvest", "Elite", "Healthy Choice", 
			"Premium Milk", "Smart Milk", "Ultra Milk", "Natureland", "Patanjali", "Vibcare", "Mapro", 
			"Himalaya", "Sunfresh", "Dairy Best", "Pure Milk Co.", "Creamline", "Everest", "Daily Dairy", 
			"Power Milk", "Fresh n Pure"};
            return brands;
        }
        // 2. Oats
        else if (ProductNames.equals("Oats")) {
            String brands[] = {"Quaker", "Saffola", "Bagrry's", "Patanjali", "Urban Basket", "True Elements", "Cornflakes Oats",
			"Nature's Path", "Healthy Harvest", "Golden Harvest", "Daily Fresh", "Royal Choice", "Premium Oats", "Elite",
			"Smart Oats", "Ultra Oats", "Organic Oats", "Wholegrain", "Fiber Plus", "Breakfast Oats", "Quick Cook",
			"Rolled Oats", "Steel Cut", "Instant Oats", "Classic Oats", "Energy Oats", "Protein Oats", "Nutri Oats", 
			"Honey Oats", "Almond Oats", "Choco Oats", "Mixed Fruit", "Mapro", "Natureland", "Farm Fresh", 
			"Healthy Choice", "Fit Oats"};
            return brands;
        }
        // 3. Soup
        else if (ProductNames.equals("Soup")) {
            String brands[] = {"Knorr", "Campbell's", "Maggi", "MTR", "Urban Basket", "Daily Fresh", "Royal Choice", "Classic Soup", "Elite", "Quick Soup", "Instant Soup", "Healthy Soup", "Premium Soup", "Smart Soup", "Golden Harvest", "Organic Soup", "Nature's Soup", "Vegetable Soup", "Chicken Soup", "Tomato Soup", "Mushroom Soup", "Sweet Corn", "Manchow Soup", "Clear Soup", "Hot & Sour", "Cream Soup", "Almond Soup", "Herbal Soup", "Fiber Soup", "Protein Soup", "Energy Soup", "Veg Delight", "Soup Plus", "Magic Soup", "Chef's Soup", "Pro Soup", "Super Soup"};
            return brands;
        }
        // 4. Noodles
        else if (ProductNames.equals("Noodles")) {
            String brands[] = {"Maggi", "Top Ramen", "Yippee", "Knorr", "Sunfeast", "Wai Wai", "Urban Basket", "Royal Choice", "Daily Fresh", "Quick Cook", "Instant Noodles", "Premium Noodles", "Elite", "Smart Noodles", "Golden Harvest", "Organic Noodles", "Chef's Choice", "Classic Noodles", "Super Noodles", "Fiber Noodles", "Protein Noodles", "Veg Delight", "Spicy Noodles", "Hot & Sour", "Creamy Noodles", "Tom Yum", "Manchow Noodles", "Magic Noodles", "Quick Bite", "Yummy Noodles", "Chef Magic", "Power Noodles", "Energy Noodles", "Pro Noodles", "Ultra Noodles", "Daily Choice", "Smart Chef"};
            return brands;
        }
        // 5. Pickle
        else if (ProductNames.equals("Pickle")) {
            String brands[] = {"Mother's Recipe", "Priya", "Kissan", "Urban Basket", "Daily Fresh", "Royal Choice", "Classic Pickle", "Elite", "Premium Pickle", "Smart Pickle", "Golden Harvest", "Organic Pickle", "Patanjali", "Homemade", "Spicy Pickle", "Mango Pickle", "Lime Pickle", "Mixed Pickle", "Carrot Pickle", "Chili Pickle", "Garlic Pickle", "Ginger Pickle", "Tomato Pickle", "Red Chili", "Lemon Pickle", "Amla Pickle", "Sweet Pickle", "Tamarind", "Green Chili", "Hot & Sour", "Chef's Pickle", "Magic Pickle", "Quick Bite", "Fiber Pickle", "Pro Pickle", "Super Pickle", "Ultra Pickle"};
            return brands;
        }
        // 6. Pasta
        else if (ProductNames.equals("Pasta")) {
            String brands[] = {"Barilla", "Del Monte", "Borges", "Urban Basket", "Daily Fresh", "Royal Choice", "Classic Pasta", "Elite", "Premium Pasta", "Smart Pasta", "Golden Harvest", "Organic Pasta", "Patanjali", "Chef's Choice", "Quick Cook", "Magic Pasta", "Whole Wheat", "Fiber Pasta", "Protein Pasta", "Super Pasta", "Ultra Pasta", "Healthy Choice", "Energy Pasta", "Vegetable Pasta", "Tomato Pasta", "Cheese Pasta", "Creamy Pasta", "Alfredo", "Spaghetti", "Fusilli", "Penne", "Macaroni", "Tasty Pasta", "Delight Pasta", "Chef Magic", "Pro Pasta", "Smart Chef"};
            return brands;
        }
        // 7. Salt
        else if (ProductNames.equals("Salt")) {
            String brands[] = {"Tata Salt", "Annapurna", "Aashirvaad", "Urban Basket", "Daily Fresh", "Royal Choice", "Classic Salt", "Elite", "Premium Salt", "Smart Salt", "Golden Harvest", "Organic Salt", "Patanjali", "Chef's Choice", "Himalaya", "Natural Salt", "Pink Salt", "Rock Salt", "Sea Salt", "Iodized Salt", "Table Salt", "Refined Salt", "Salt Plus", "Quick Salt", "Healthy Salt", "Fiber Salt", "Mineral Salt", "Pro Salt", "Super Salt", "Ultra Salt", "Daily Choice", "Smart Chef", "Premium Choice", "Elite Choice", "Golden Salt", "Pure Salt", "Crystal Salt"};
            return brands;
        }
        // 8. Ghee
        else if (ProductNames.equals("Ghee")) {
            String brands[] = {"Amul", "Patanjali", "Mother Dairy", "Britannia", "Urban Basket", "Daily Fresh", "Royal Choice", "Classic Ghee", "Elite", "Premium Ghee", "Smart Ghee", "Golden Harvest", "Organic Ghee", "Homemade", "Healthy Choice", "Farm Fresh", "True Elements", "Nutri Ghee", "Sunfresh", "Elite Farm", "Daily Choice", "Smart Chef", "Ultra Ghee", "Pro Ghee", "Energy Ghee", "Protein Ghee", "Fiber Ghee", "Chef's Choice", "Magic Ghee", "Quick Cook", "Natureland", "Mapro", "Himalaya", "Fresh n Pure", "Home Farm", "Everest", "Aavin"};
            return brands;
        }
        // 9. Rava
        else if (ProductNames.equals("Rava")) {
            String brands[] = {"Sujata", "Fortune", "Aashirvaad", "Urban Basket", "Daily Fresh", "Royal Choice", "Classic Rava", "Elite", "Premium Rava", "Smart Rava", "Golden Harvest", "Organic Rava", "Patanjali", "Chef's Choice", "True Elements", "Natureland", "Healthy Choice", "Fiber Rava", "Protein Rava", "Super Rava", "Ultra Rava", "Quick Cook", "Magic Rava", "Daily Choice", "Smart Chef", "Energy Rava", "Power Rava", "Delight Rava", "Premium Choice", "Golden Rava", "Elite Choice", "Fresh n Pure", "Mapro", "Sunfresh", "Home Farm", "Everest", "Daily Delight"};
            return brands;
        }
        // 10. Paneer
        else if (ProductNames.equals("Paneer")) {
            String brands[] = {"Amul", "Gowardhan", "Milky Mist", "Patanjali", "Urban Basket", "Daily Fresh", "Royal Choice", "Classic Paneer", "Elite", "Premium Paneer", "Smart Paneer", "Golden Harvest", "Organic Paneer", "Homemade", "Healthy Choice", "Farm Fresh", "True Elements", "Nutri Paneer", "Sunfresh", "Elite Farm", "Daily Choice", "Smart Chef", "Ultra Paneer", "Pro Paneer", "Energy Paneer", "Protein Paneer", "Fiber Paneer", "Chef's Choice", "Magic Paneer", "Quick Cook", "Natureland", "Mapro", "Himalaya", "Fresh n Pure", "Home Farm", "Everest", "Nandini"};
            return brands;
        }
        // 11. Tea
        else if (ProductNames.equals("Tea")) {
            String brands[] = {"Tata Tea", "Red Label", "Taj Mahal", "Society", "Wagh Bakri", "Urban Basket", "Daily Fresh", "Royal Choice", "Lipton", "Tetley", "Organic India", "Twinings", "Goodricke", "Girnar", "Marvel", "Pataka", "Tulsi Tea", "Green Tea", "Lemon Tea", "Masala Tea", "Assam Tea", "Darjeeling", "Nilgiri", "White Tea", "Oolong", "Herbal Tea", "Earl Grey", "Matcha", "Chai Point", "Chaayos", "TGL Co.", "Te-A-Me", "Vahdam", "Teamonk", "The Tea Shelf", "Udyan", "Karma Kettle"};
            return brands;
        }
        // 12. Coffee
        else if (ProductNames.equals("Coffee")) {
            String brands[] = {"Nescafe", "Bru", "Davidoff", "Starbucks", "Continental", "Urban Basket", "Daily Fresh", "Royal Choice", "Blue Tokai", "Sleepy Owl", "Araku", "Third Wave", "Flying Squirrel", "Hatti Kaapi", "Narasu's", "Leo Coffee", "Cothas", "Bayar's", "Sunbean", "Tata Coffee", "CCD", "Lavazza", "Illy", "Country Bean", "Rage Coffee", "Beanly", "Seven Beans", "KC Roasters", "TGL Coffee", "Great Indian", "SLO Coffee", "Black Baza", "Halli Berri", "Kaffa", "Ainmane", "Malgudi", "Minerva"};
            return brands;
        }
        // 13. Biscuits
        else if (ProductNames.equals("Biscuits")) {
            String brands[] = {"Parle-G", "Britannia", "Sunfeast", "Priya Gold", "McVitie's", "Urban Basket", "Daily Fresh", "Royal Choice", "Oreo", "Bourbon", "Hide & Seek", "Good Day", "Marie Gold", "Tiger", "Monaco", "Krack Jack", "Unibic", "Dukes", "Bector's", "Anmol", "Cremica", "Bisk Farm", "Haldiram's", "Patanjali", "Cadbury", "Lotus Biscoff", "Tiffany", "NutriChoice", "Dark Fantasy", "Jim Jam", "Happy Happy", "Nice", "Top", "Gluco", "Krunch", "Potaza", "Treat"};
            return brands;
        }
        // 14. Shampoo
        else if (ProductNames.equals("Shampoo")) {
            String brands[] = {"Head & Shoulders", "Pantene", "Dove", "Sunsilk", "Clinic Plus", "Urban Basket", "Daily Fresh", "Royal Choice", "L'Oreal", "Tresemme", "Himalaya", "Biotique", "Mamaearth", "WOW Skin", "Indulekha", "Khadi", "Vatika", "Matrix", "Schwarzkopf", "Meera", "Karthika", "Chik", "Nyle", "Fiama", "Garnier", "Park Avenue", "Beardo", "Ustraa", "Mamaearth", "Good Vibes", "Plum", "WishCare", "Bare Anatomy", "Love Beauty", "Ayush", "Johnson's"};
            return brands;
        }
        // 15. Toothpaste
        else if (ProductNames.equals("Toothpaste")) {
            String brands[] = {"Colgate", "Pepsodent", "Close Up", "Sensodyne", "Oral-B", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Dabur Red", "Meswak", "Babool", "Vicco", "Himalaya", "Ajanta", "Anchor", "Vantej", "Glister", "Aquafresh", "Crest", "Promise", "Dant Rakshak", "Ayush", "Herbodent", "Sudantha", "Arimedadi", "Charcoal", "Sparkling", "Kids Gel", "Sensitive", "Gum Care", "Salt", "Lemon", "Neem", "Clove", "Fresh", "White"};
            return brands;
        }
        // 16. Rice
        else if (ProductNames.equals("Rice")) {
            String brands[] = {"India Gate", "Daawat", "Kohinoor", "Lal Qilla", "Fortune", "Urban Basket", "Daily Fresh", "Royal Choice", "Aeroplane", "Double Bull", "Shakti Bhog", "Unity", "Dunar", "Basmati", "Sona Masuri", "Kolam", "Brown Rice", "Black Rice", "Red Rice", "Jasmine", "Idli Rice", "Broken Rice", "Govind Bhog", "Wada Kolam", "HMT Rice", "Ponni Rice", "Ambemohar", "Dubar", "Tibar", "Mini Mogra", "Mogra", "Patanjali", "Aashirvaad", "Vedaka", "Elite", "Nandini", "Heritage"};
            return brands;
        }
        // 17. Cooking Oil
        else if (ProductNames.equals("Cooking Oil")) {
            String brands[] = {"Fortune", "Saffola", "Dhara", "Sweekar", "Sundrop", "Urban Basket", "Daily Fresh", "Royal Choice", "Dalda", "Emami", "Engine", "Patanjali", "Ruchi", "Gemini", "Nature Fresh", "Sunrich", "Priya", "Gold Winner", "Freedom", "Idhayam", "VVD", "Anik", "Hudson", "Oleev", "Figaro", "Bertolli", "Leonardo", "Del Monte", "Borges", "Gully", "KTC", "Parachute", "Kl7", "Ankur", "Tez", "Gagan", "Gowardhan"};
            return brands;
        }
        // 18. Flour
        else if (ProductNames.equals("Flour")) {
            String brands[] = {"Aashirvaad", "Pillsbury", "Fortune", "Shakti Bhog", "Annapurna", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Nature Fresh", "Silver Coin", "Rajdhani", "Sujata", "Lal Qilla", "Elite", "24 Mantra", "Organic Tattva", "Vedaka", "True Elements", "P Mark", "Parampara", "Taste for Life", "Safe Harvest", "Manna", "NutroActive", "Jiwa", "Agrofresh", "Aura", "Tenali Double", "Nandini", "Heritage", "Amul", "Gowardhan", "Chakki Fresh", "MP Sharbati", "Multigrain", "Missi Roti"};
            return brands;
        }
        // 19. Pulses
        else if (ProductNames.equals("Pulses")) {
            String brands[] = {"Tata Sampann", "24 Mantra", "Organic Tattva", "Vedaka", "Fortune", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Rajdhani", "Shakti Bhog", "Elite", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Nandini", "Heritage", "Amul", "Mother Dairy", "Urban Platter", "Organic India", "Sri Sri", "Borges", "Del Monte", "Keya"};
            return brands;
        }
        // 20. Spices
        else if (ProductNames.equals("Spices")) {
            String brands[] = {"MDH", "Everest", "Catch", "MTR", "Badshah", "Urban Basket", "Daily Fresh", "Royal Choice", "Ramdev", "Sakthi", "Aachi", "Eastern", "Tata Sampann", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Urban Platter", "Organic India", "24 Mantra", "Patanjali", "Smith & Jones", "Ching's", "Mother's Recipe", "Nilon's", "Vikas", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "Garam Masala", "Chaat Masala"};
            return brands;
        }
        // 21. Sugar
        else if (ProductNames.equals("Sugar")) {
            String brands[] = {"Trust", "Mawana", "Dhampure", "Parry's", "Uttam", "Urban Basket", "Daily Fresh", "Royal Choice", "Dalmia", "Renuka", "EID Parry", "Madhur", "Patanjali", "Vedaka", "Fortune", "Tata", "24 Mantra", "Organic Tattva", "Urban Platter", "Bura", "Misri", "Jaggery Powder", "Brown Sugar", "Cube Sugar", "Sachet", "Demerara", "Stevia", "Sugar Free", "Double Refined", "Sulfur Free", "Organic Sugar", "White Sugar", "Crystal", "Fine Grain", "Confectioners", "Icing", "Castor"};
            return brands;
        }
        // 22. Soap
        else if (ProductNames.equals("Soap")) {
            String brands[] = {"Dettol", "Lifebuoy", "Lux", "Dove", "Pears", "Urban Basket", "Daily Fresh", "Royal Choice", "Santoor", "Medimix", "Cinthol", "Hamam", "Margo", "Fiama", "Vivel", "Rexona", "Liril", "Godrej No.1", "Patanjali", "Himalaya", "Biotique", "Khadi", "Park Avenue", "Wild Stone", "Denver", "Yardley", "Mysore Sandal", "Chandrika", "Nivea", "Johnson's", "Baby Dove", "Sebamed", "Cetaphil", "Neutrogena", "Joy", "Ayush", "Savlon"};
            return brands;
        }
        // 23. Detergent Powder
        else if (ProductNames.equals("Detergent Powder")) {
            String brands[] = {"Surf Excel", "Ariel", "Tide", "Rin", "Wheel", "Urban Basket", "Daily Fresh", "Royal Choice", "Ghadi", "Nirma", "Henko", "Mr. White", "Fena", "Pataka", "Patanjali", "Himalaya", "Safe Wash", "Ezee", "Genteel", "Comfort", "Vanish", "Ujala", "Synergy", "Active Wheel", "More Light", "Sunshine", "Power Wash", "Super Wash", "Elite Wash", "Smart Wash", "Pro Wash", "Nature Wash", "Ocean Fresh", "Lemon Fresh", "Top Load", "Front Load", "Matic"};
            return brands;
        }
        // 24. Detergent Bar
        else if (ProductNames.equals("Detergent Bar")) {
            String brands[] = {"Rin", "Surf Excel", "Ariel", "Wheel", "Urban Basket", "Daily Fresh", "Royal Choice", "Nirma", "Ghadi", "Fena", "Patanjali", "Vim Bar", "Exo Bar", "Pril Bar", "Odopic", "Dettol Bar", "Lifebuoy Bar", "Hamam Bar", "Lux Bar", "Dove Bar", "Pears Bar", "Santoor Bar", "Cinthol Bar", "Margo Bar", "Savlon Bar", "Medimix Bar", "Khadi Bar", "Ayush Bar", "Himalaya Bar", "Biotique Bar", "Johnson's Bar", "Nivea Bar", "Park Avenue Bar", "Wild Stone Bar", "Denver Bar", "Yardley Bar"};
            return brands;
        }
        // 25. Dishwash Bar
        else if (ProductNames.equals("Dishwash Bar")) {
            String brands[] = {"Vim", "Exo", "Pril", "Odopic", "Nirma", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Gagan", "Sabena", "Sparkle", "Cleanzo", "Joy", "Dettol", "Savlon", "Lifebuoy", "Godrej", "Tide", "Ariel", "Surf Excel", "Wheel", "Rin", "Ghadi", "Fena", "Xpert", "Safe Chem", "Gully", "Harpic", "Lizol", "Colin", "Dettol Soap", "Savlon Soap", "Domex", "Kiwi", "Cherry", "Waxpol"};
            return brands;
        }
        // 26. Floor Cleaner
        else if (ProductNames.equals("Floor Cleaner")) {
            String brands[] = {"Lizol", "Harpic", "Domex", "Dettol", "Savlon", "Urban Basket", "Daily Fresh", "Royal Choice", "Nimyle", "Colin", "White Phenyl", "Green Phenyl", "Black Phenyl", "Pine Oil", "Lemon Floor", "Floral Floor", "Jasmine Floor", "Rose Floor", "Lavender", "Anti-Bacterial", "Eco-Friendly", "Herbal Floor", "Gaunyle", "Patanjali", "Himalaya", "Biotique", "Mamaearth", "WOW", "Pax", "Strategi", "Viroff", "Saniter", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim"};
            return brands;
        }
        // 27. Toilet Cleaner
        else if (ProductNames.equals("Toilet Cleaner")) {
            String brands[] = {"Harpic", "Domex", "Sanifresh", "Lizol", "Dettol", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Himalaya", "Biotique", "Khadi", "Strategic", "Pax", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf Excel", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra", "Super", "Nature"};
            return brands;
        }
        // 28. Handwash
        else if (ProductNames.equals("Handwash")) {
            String brands[] = {"Dettol", "Lifebuoy", "Savlon", "Palmolive", "Santoor", "Urban Basket", "Daily Fresh", "Royal Choice", "Dove", "Pears", "Fiama", "Vivel", "Lux", "Himalaya", "Patanjali", "Biotique", "Khadi", "Mamaearth", "WOW", "Good Vibes", "Plum", "Joy", "Ayush", "Godrej Protekt", "Nature Protect", "SterloMax", "Bacto-V", "Saniter", "Pax", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic"};
            return brands;
        }
        // 29. Sanitizer
        else if (ProductNames.equals("Sanitizer")) {
            String brands[] = {"Dettol", "Lifebuoy", "Savlon", "Himalaya", "SterloMax", "Urban Basket", "Daily Fresh", "Royal Choice", "Godrej Protekt", "Dabur", "Patanjali", "Bacto-V", "Saniter", "Pax", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nivea", "Dove", "Lux", "Santoor", "Cinthol", "Hamam", "Margo", "Fiama", "Vivel", "Rexona", "Liril", "Khadi", "Biotique", "Mamaearth", "WOW"};
            return brands;
        }
        // 30. Face Wash
        else if (ProductNames.equals("Face Wash")) {
            String brands[] = {"Himalaya", "Neutrogena", "Pond's", "Clean & Clear", "Garnier", "Urban Basket", "Daily Fresh", "Royal Choice", "L'Oreal", "Nivea", "Dove", "Lakme", "Mamaearth", "WOW", "Biotique", "Khadi", "Joy", "VLCC", "Lotus", "Aroma Magic", "Everyuth", "Fair & Lovely", "Vicco", "Patanjali", "Ayush", "Good Vibes", "Plum", "WishCare", "Minimalist", "The Derma Co", "Dot & Key", "mCaffeine", "Simple", "Cetaphil", "Sebamed", "Episoft", "Saslic"};
            return brands;
        }
        // 31. Hair Oil
        else if (ProductNames.equals("Hair Oil")) {
            String brands[] = {"Parachute", "Marico", "Dabur Amla", "Bajaj Almond", "Navratna", "Urban Basket", "Daily Fresh", "Royal Choice", "Kesh King", "Indulekha", "Patanjali", "Himalaya", "Biotique", "Mamaearth", "WOW", "Sesa", "Jaborandi", "Cantharidine", "Mahabhringraj", "Coconut Oil", "Almond Oil", "Mustard Oil", "Olive Oil", "Castor Oil", "Argan Oil", "Onion Oil", "Tea Tree", "Rosemary", "Bhringraj", "Neem Oil", "Amla Oil", "Shikakai", "Brahmi", "Hibiscus", "Fenugreek", "Kamasutra", "Wild Stone"};
            return brands;
        }
        // 32. Body Lotion
        else if (ProductNames.equals("Body Lotion")) {
            String brands[] = {"Vaseline", "Nivea", "Pond's", "Dove", "Himalaya", "Urban Basket", "Daily Fresh", "Royal Choice", "Biotique", "Mamaearth", "WOW", "Joy", "VLCC", "Lotus", "Garnier", "Lakme", "Parachute", "Patanjali", "Khadi", "Everyuth", "Aroma Magic", "Good Vibes", "Plum", "WishCare", "Minimalist", "The Derma Co", "Dot & Key", "mCaffeine", "Simple", "Cetaphil", "Sebamed", "Aveeno", "Jergens", "Lubriderm", "Eucerin", "St. Ives", "Palmer's"};
            return brands;
        }
        // 33. Talcum Powder
        else if (ProductNames.equals("Talcum Powder")) {
            String brands[] = {"Pond's", "Nycil", "Dermicool", "Shower to Shower", "Wild Stone", "Urban Basket", "Daily Fresh", "Royal Choice", "Cinthol", "Santoor", "Yardley", "Enchanteur", "Spinz", "Godrej No.1", "Himalaya", "Patanjali", "Biotique", "Khadi", "Johnson's", "Baby Dove", "Himalaya Baby", "Mamaearth", "WOW", "Denver", "Park Avenue", "Fogg", "Axe", "Set Wet", "He", "Layer'r", "Engage", "Old Spice", "Nivea", "BoroPlus", "BoroLine", "Navratna", "Zandu"};
            return brands;
        }
        // 34. Deodorant
        else if (ProductNames.equals("Deodorant")) {
            String brands[] = {"Fogg", "Engage", "Wild Stone", "Axe", "Nivea", "Urban Basket", "Daily Fresh", "Royal Choice", "Denver", "Park Avenue", "Set Wet", "He", "Layer'r", "Old Spice", "Yardley", "Enchanteur", "Spinz", "Cinhol", "Santoor", "Himalaya", "Patanjali", "Biotique", "Khadi", "Mamaearth", "WOW", "Adidas", "Nike", "Reebok", "Puma", "United Colors", "Davidoff", "Calvin Klein", "Hugo Boss", "Tommy Hilfiger", "Lacoste", "Burberry", "Gucci"};
            return brands;
        }
        // 35. Perfume
        else if (ProductNames.equals("Perfume")) {
            String brands[] = {"Fogg", "Engage", "Wild Stone", "Skinn", "Denver", "Urban Basket", "Daily Fresh", "Royal Choice", "Park Avenue", "Yardley", "Enchanteur", "Adidas", "Nike", "United Colors", "Davidoff", "Calvin Klein", "Hugo Boss", "Tommy Hilfiger", "Lacoste", "Burberry", "Gucci", "Armani", "Versace", "Dior", "Chanel", "YSL", "Prada", "Hermes", "Cartier", "Bvlgari", "Montblanc", "Axe", "Nivea", "Layer'r", "Old Spice", "Police", "Jaguar"};
            return brands;
        }
        // 36. Face Cream
        else if (ProductNames.equals("Face Cream")) {
            String brands[] = {"Fair & Lovely", "Pond's", "Olay", "Garnier", "L'Oreal", "Urban Basket", "Daily Fresh", "Royal Choice", "Nivea", "Dove", "Lakme", "Mamaearth", "WOW", "Biotique", "Khadi", "Joy", "VLCC", "Lotus", "Aroma Magic", "Everyuth", "Vicco", "Patanjali", "Ayush", "Good Vibes", "Plum", "WishCare", "Minimalist", "The Derma Co", "Dot & Key", "mCaffeine", "Simple", "Cetaphil", "Sebamed", "Aveeno", "Jergens", "Lubriderm", "Eucerin"};
            return brands;
        }
        // 37. Sunscreen
        else if (ProductNames.equals("Sunscreen")) {
            String brands[] = {"Lotus Herbals", "Neutrogena", "Lakme", "Pond's", "Garnier", "Urban Basket", "Daily Fresh", "Royal Choice", "L'Oreal", "Nivea", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "VLCC", "Aroma Magic", "Everyuth", "Patanjali", "Ayush", "Good Vibes", "Plum", "WishCare", "Minimalist", "The Derma Co", "Dot & Key", "mCaffeine", "Simple", "Cetaphil", "Sebamed", "La Roche-Posay", "Vichy", "Avene", "Bioderma", "Eucerin", "Banana Boat", "Coppertone"};
            return brands;
        }
        // 38. Lipstick
        else if (ProductNames.equals("Lipstick")) {
            String brands[] = {"Lakme", "Maybelline", "L'Oreal", "Revlon", "Colorbar", "Urban Basket", "Daily Fresh", "Royal Choice", "Sugar", "Faces Canada", "Nykaa", "Kay Beauty", "MyGlamm", "Mac", "Bobbi Brown", "Clinique", "Estee Lauder", "Chanel", "Dior", "YSL", "Prada", "Hermes", "Cartier", "Bvlgari", "Montblanc", "Swiss Beauty", "Blue Heaven", "Elle 18", "Street Wear", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Good Vibes", "Plum"};
            return brands;
        }
        // 39. Kajal
        else if (ProductNames.equals("Kajal")) {
            String brands[] = {"Lakme", "Maybelline", "L'Oreal", "Revlon", "Colorbar", "Urban Basket", "Daily Fresh", "Royal Choice", "Sugar", "Faces Canada", "Nykaa", "Kay Beauty", "MyGlamm", "Mac", "Bobbi Brown", "Clinique", "Estee Lauder", "Himalaya", "Patanjali", "Biotique", "Khadi", "Lotus", "VLCC", "Aroma Magic", "Blue Heaven", "Elle 18", "Street Wear", "Swiss Beauty", "Plum", "Mamaearth", "WOW", "Good Vibes", "Ayush", "Vicco", "Charmis", "Nivea", "Dove"};
            return brands;
        }
        // 40. Nail Polish
        else if (ProductNames.equals("Nail Polish")) {
            String brands[] = {"Lakme", "Maybelline", "L'Oreal", "Revlon", "Colorbar", "Urban Basket", "Daily Fresh", "Royal Choice", "Sugar", "Faces Canada", "Nykaa", "Kay Beauty", "MyGlamm", "Mac", "OPI", "Sally Hansen", "Essie", "Swiss Beauty", "Blue Heaven", "Elle 18", "Street Wear", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Good Vibes", "Plum", "WishCare", "Color Show", "Gel Finish", "Matte Look", "Sparkle", "French Manicure", "Nail Growth", "Top Coat"};
            return brands;
        }
        // 41. Shaving Cream
        else if (ProductNames.equals("Shaving Cream")) {
            String brands[] = {"Gillette", "Old Spice", "Park Avenue", "Wild Stone", "Denver", "Urban Basket", "Daily Fresh", "Royal Choice", "Godrej", "Vi-John", "Vicco", "Patanjali", "Himalaya", "Biotique", "Khadi", "Beardo", "Ustraa", "The Man Company", "Bombay Shaving Co", "LetsShave", "Nivea Men", "Axe", "Set Wet", "He", "Yardley", "Palmolive", "Colgate", "Dettol", "Savlon", "Lifebuoy", "Santoor", "Cinthol", "Hamam", "Margo", "Fiama", "Vivel", "Rexona"};
            return brands;
        }
        // 42. Razors
        else if (ProductNames.equals("Razors")) {
            String brands[] = {"Gillette", "7 O'Clock", "Super-Max", "Laser", "Dorco", "Urban Basket", "Daily Fresh", "Royal Choice", "LetsShave", "Bombay Shaving Co", "Beardo", "Ustraa", "The Man Company", "Schick", "Bic", "Wilkinson Sword", "Harry's", "Dollar Shave Club", "Venus", "Sirona", "Sanfe", "Carmesi", "Patanjali", "Himalaya", "Dettol", "Savlon", "Godrej", "Park Avenue", "Wild Stone", "Denver", "Axe", "Set Wet", "He", "Yardley", "Old Spice", "Vi-John", "Vicco"};
            return brands;
        }
        // 43. Sanitary Pads
        else if (ProductNames.equals("Sanitary Pads")) {
            String brands[] = {"Whisper", "Stayfree", "Sofy", "Kotex", "Carefree", "Urban Basket", "Daily Fresh", "Royal Choice", "V-Guard", "Paree", "Bella", "Everteen", "Sirona", "Sanfe", "Carmesi", "Nua", "Azah", "Plush", "Pee Safe", "Patanjali", "Himalaya", "Ayush", "Mamaearth", "WOW", "Biotique", "Khadi", "Johnson's", "Eveready", "Duracell", "Nippo", "Panasonic", "Sony", "Energizer", "AmazonBasics", "Envie", "Powercell", "Toshiba"};
            return brands;
        }
        // 44. Diapers
        else if (ProductNames.equals("Diapers")) {
            String brands[] = {"Pampers", "Huggies", "MamyPoko", "Himalaya", "Libero", "Urban Basket", "Daily Fresh", "Royal Choice", "Supples", "Teddyy", "Little's", "Babyhug", "Patanjali", "Johnson's", "Mamaearth", "WOW", "Biotique", "Khadi", "Bambo Nature", "Seventh Generation", "Honest Company", "Snuggy", "Wipro Baby", "Chicco", "Mee Mee", "LuvLap", "Pigeon", "Sebamed", "Aveeno", "Cetaphil", "Johnson's", "Dove Baby", "Himalaya Baby", "Patanjali Baby", "Mamaearth Baby", "WOW Baby", "Biotique Baby"};
            return brands;
        }
        // 45. Baby Wipes
        else if (ProductNames.equals("Baby Wipes")) {
            String brands[] = {"Johnson's", "Pampers", "Huggies", "MamyPoko", "Himalaya", "Urban Basket", "Daily Fresh", "Royal Choice", "Mother Sparsh", "WaterWipes", "Little's", "Babyhug", "Patanjali", "Mamaearth", "WOW", "Biotique", "Khadi", "Chicco", "Mee Mee", "LuvLap", "Pigeon", "Sebamed", "Aveeno", "Cetaphil", "Dove Baby", "Patanjali Baby", "Mamaearth Baby", "WOW Baby", "Biotique Baby", "Supples", "Teddyy", "Snuggy", "Wipro Baby", "Silk", "Soft", "Gentle", "Pure"};
            return brands;
        }
        // 46. Milk Powder
        else if (ProductNames.equals("Milk Powder")) {
            String brands[] = {"Amulya", "Nestle EveryDay", "Dairy Whitener", "Sagar", "Nandini", "Urban Basket", "Daily Fresh", "Royal Choice", "Mother Dairy", "Britannia", "Heritage", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Amul", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Epigamia"};
            return brands;
        }
        // 47. Health Drinks
        else if (ProductNames.equals("Health Drinks")) {
            String brands[] = {"Horlicks", "Complan", "Bournvita", "Boost", "Milo", "Urban Basket", "Daily Fresh", "Royal Choice", "Protinex", "Patanjali", "Himalaya", "Amway Nutrilite", "Ensure", "Pediasure", "Women's Horlicks", "Junior Horlicks", "Mother's Horlicks", "Lite Horlicks", "Gold Horlicks", "Viva", "Maltova", "Aktavite", "Ovaltine", "Nesquik", "Tang", "Rasna", "Glucon-D", "Enerzal", "Gatorade", "PediaSure", "Protinex", "Threptin", "Revital", "Seven Seas", "Apollo", "Zandu", "Dabur"};
            return brands;
        }
        // 48. Fruit Juice
        else if (ProductNames.equals("Fruit Juice")) {
            String brands[] = {"Real", "Tropicana", "Paper Boat", "B Natural", "Frooti", "Urban Basket", "Daily Fresh", "Royal Choice", "Maaza", "Slice", "7Up", "Pepsi", "Coke", "Minute Maid", "Appy Fizz", "Safal", "Patanjali", "Himalaya", "Organic India", "24 Mantra", "Raw Pressery", "Epigamia", "Coolberg", "Ocean Beverage", "Alo Frut", "Hector Beverages", "Keventers", "Hamdard", "Rooh Afza", "Mapro", "Mala's", "Guruji", "Hitkary", "Ganesh", "Haldiram's", "Bikano", "Priya"};
            return brands;
        }
        // 49. Cold Drinks
        else if (ProductNames.equals("Cold Drinks")) {
            String brands[] = {"Coca-Cola", "Pepsi", "Thums Up", "Sprite", "Limca", "Urban Basket", "Daily Fresh", "Royal Choice", "Mountain Dew", "Fanta", "Mirinda", "7Up", "Appy Fizz", "Frooti", "Maaza", "Slice", "Minute Maid", "Coke Zero", "Diet Coke", "Pepsi Black", "Red Bull", "Monster", "Sting", "Cloud 9", "Ocean", "Coolberg", "Ginger Ale", "Tonic Water", "Jeera Soda", "Paper Boat Soda", "Lahori Zeera", "Sosyo", "Bovonto", "Bindu", "Catch Soda", "Bisleri Soda", "Kinley Soda"};
            return brands;
        }
        // 50. Bottled Water
        else if (ProductNames.equals("Bottled Water")) {
            String brands[] = {"Bisleri", "Kinley", "Aquafina", "Himalayan", "Rail Neer", "Urban Basket", "Daily Fresh", "Royal Choice", "Vedica", "Bailey", "Qua", "Evian", "Perrier", "Veen", "Aava", "Mulshi", "Kingfisher", "Oxyrich", "Biladi", "Catch", "Tata Water", "Divya Jal", "Patanjali", "Nandini", "Heritage", "Amul", "Mother Dairy", "Urban Platter", "Organic India", "24 Mantra", "Smart Water", "Vitamin Water", "Alkaline Water", "Sparkling Water", "Flavored Water", "Copper Water", "Zinc Water"};
            return brands;
        }
        // 51. Noodles (Instant)
        else if (ProductNames.equals("Instant Noodles")) {
            String brands[] = {"Maggi", "Yippee", "Top Ramen", "Ching's Secret", "Wai Wai", "Urban Basket", "Daily Fresh", "Royal Choice", "Knorr", "Sunfeast", "Patanjali", "Joymee", "Mama", "Nissan", "Indomie", "Samyang", "Nongshim", "Koka", "Maruchan", "Sapporo Ichiban", "Pot Noodle", "Cup Noodles", "Samyang Buldak", "Shin Ramyun", "Soba", "Udon", "Ramen", "Glass Noodles", "Rice Noodles", "Soya Noodles", "Wheat Noodles", "Millet Noodles", "Oats Noodles", "Corn Noodles", "Spicy Noodles", "Cheesy Noodles", "Tomato Noodles"};
            return brands;
        }
        // 52. Pasta (Dry)
        else if (ProductNames.equals("Dry Pasta")) {
            String brands[] = {"Barilla", "Del Monte", "Borges", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Chef's Choice", "Quick Cook", "Magic Pasta", "Whole Wheat", "Fiber Pasta", "Protein Pasta", "Super Pasta", "Ultra Pasta", "Healthy Choice", "Energy Pasta", "Vegetable Pasta", "Tomato Pasta", "Cheese Pasta", "Creamy Pasta", "Alfredo", "Spaghetti", "Fusilli", "Penne", "Macaroni", "Tasty Pasta", "Delight Pasta", "Chef Magic", "Pro Pasta", "Smart Chef", "Elite Pasta", "Premium Pasta", "Golden Harvest", "Organic Pasta", "Homemade", "Artisan"};
            return brands;
        }
        // 53. Macaroni
        else if (ProductNames.equals("Macaroni")) {
            String brands[] = {"Borges", "Del Monte", "Barilla", "Urban Basket", "Daily Fresh", "Royal Choice", "Sunfeast", "Maggi", "Yippee", "Ching's", "Patanjali", "Bambino", "MTR", "Sujata", "Fortune", "Aashirvaad", "Vedaka", "Elite", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad"};
            return brands;
        }
        // 54. Vermicelli (Sewai)
        else if (ProductNames.equals("Vermicelli")) {
            String brands[] = {"Bambino", "MTR", "Sujata", "Fortune", "Aashirvaad", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Elite", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Smith & Jones", "Ching's", "Mother's Recipe", "Nilon's"};
            return brands;
        }
        // 55. Oats (Instant)
        else if (ProductNames.equals("Instant Oats")) {
            String brands[] = {"Quaker", "Saffola", "Bagrry's", "Patanjali", "Urban Basket", "Daily Fresh", "Royal Choice", "True Elements", "Cornflakes Oats", "Nature's Path", "Healthy Harvest", "Golden Harvest", "Premium Oats", "Elite", "Smart Oats", "Ultra Oats", "Organic Oats", "Wholegrain", "Fiber Plus", "Breakfast Oats", "Quick Cook", "Rolled Oats", "Steel Cut", "Classic Oats", "Energy Oats", "Protein Oats", "Nutri Oats", "Honey Oats", "Almond Oats", "Choco Oats", "Mixed Fruit", "Mapro", "Natureland", "Farm Fresh", "Healthy Choice", "Fit Oats", "Kellogg's"};
            return brands;
        }
        // 56. Cornflakes
        else if (ProductNames.equals("Cornflakes")) {
            String brands[] = {"Kellogg's", "Bagrry's", "Patanjali", "Saffola", "Urban Basket", "Daily Fresh", "Royal Choice", "True Elements", "Nestle", "Post", "General Mills", "Quaker", "Nature's Path", "Organic Tattva", "24 Mantra", "Vedaka", "Elite", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya"};
            return brands;
        }
        // 57. Muesli
        else if (ProductNames.equals("Muesli")) {
            String brands[] = {"Bagrry's", "Kellogg's", "True Elements", "Saffola", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Nestle", "Quaker", "Nature's Path", "Organic Tattva", "24 Mantra", "Vedaka", "Elite", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Yoga Bar", "Soulfull"};
            return brands;
        }
        // 58. Honey
        else if (ProductNames.equals("Honey")) {
            String brands[] = {"Dabur", "Patanjali", "Saffola", "Zandu", "Apis", "Urban Basket", "Daily Fresh", "Royal Choice", "Baidyanath", "Himalaya", "Organic India", "Under The Mango Tree", "Urban Platter", "Organic Tattva", "24 Mantra", "Vedaka", "Elite", "Heritage", "Nandini", "Amul", "Mother Dairy", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Smith & Jones"};
            return brands;
        }
        // 59. Jam
        else if (ProductNames.equals("Jam")) {
            String brands[] = {"Kissan", "Mala's", "Mapro", "Cremica", "Borges", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "VLCC", "Lotus", "Garnier", "Lakme", "Parachute", "Khadi Herbal", "Everyuth", "Aroma Magic", "Good Vibes", "Plum", "WishCare", "Minimalist", "The Derma Co", "Dot & Key", "mCaffeine", "Simple", "Cetaphil", "Sebamed", "Aveeno", "Jergens", "Lubriderm"};
            return brands;
        }
        // 60. Peanut Butter
        else if (ProductNames.equals("Peanut Butter")) {
            String brands[] = {"Pintola", "Disano", "Alpino", "Sundrop", "Dr. Oetker", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Saffola", "Bagrry's", "True Elements", "Yoga Bar", "Soulfull", "MuscleBlaze", "MyProtein", "Asitis", "BigMuscles", "Nutrela", "Veeba", "FunFoods", "Nilon's", "Mother's Recipe", "Priya", "Sakthi", "Aachi", "Eastern", "MDH", "Everest", "Catch", "MTR", "Badshah", "Ramdev", "Sunrise", "Suhana", "Smith & Jones", "Ching's"};
            return brands;
        }
        // 61. Mayonnaise
        else if (ProductNames.equals("Mayonnaise")) {
            String brands[] = {"FunFoods", "Veeba", "Del Monte", "Hellmann's", "Heinz", "Urban Basket", "Daily Fresh", "Royal Choice", "Cremica", "Wingreens", "Amul", "Mother Dairy", "Britannia", "Nandini", "Heritage", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "VLCC", "Lotus", "Garnier", "Lakme", "Parachute", "Everyuth", "Aroma Magic", "Good Vibes", "Plum"};
            return brands;
        }
        // 62. Bread
        else if (ProductNames.equals("Bread")) {
            String brands[] = {"Britannia", "Modern", "English Oven", "Harvest Gold", "Bonn", "Urban Basket", "Daily Fresh", "Royal Choice", "More", "Big Bazaar", "Reliance Fresh", "Nature's Basket", "Spencer's", "Spar", "HyperCity", "Metro", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi"};
            return brands;
        }
        // 63. Butter
        else if (ProductNames.equals("Butter")) {
            String brands[] = {"Amul", "Mother Dairy", "Britannia", "Nandini", "Heritage", "Urban Basket", "Daily Fresh", "Royal Choice", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Epigamia", "Anchor", "Lurpak", "President", "Kerrygold"};
            return brands;
        }
        // 64. Cheese
        else if (ProductNames.equals("Cheese")) {
            String brands[] = {"Amul", "Britannia", "Mother Dairy", "Milky Mist", "Go Cheese", "Urban Basket", "Daily Fresh", "Royal Choice", "Nandini", "Heritage", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Epigamia", "Laughing Cow", "Kraft", "Philadelphia"};
            return brands;
        }
        // 65. Eggs
        else if (ProductNames.equals("Eggs")) {
            String brands[] = {"Eggoz", "Hovon", "Suguna", "SKM", "Urban Basket", "Daily Fresh", "Royal Choice", "Nandini", "Heritage", "Amul", "Mother Dairy", "Britannia", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Epigamia"};
            return brands;
        }
        // 66. Chicken
        else if (ProductNames.equals("Chicken")) {
            String brands[] = {"Zorabian", "Venky's", "Godrej Real Good", "Suguna", "Urban Basket", "Daily Fresh", "Royal Choice", "FreshToHome", "Licious", "BigBasket", "Reliance Fresh", "Nature's Basket", "Spencer's", "Spar", "HyperCity", "Metro", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Britannia", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita"};
            return brands;
        }
        // 67. Fish
        else if (ProductNames.equals("Fish")) {
            String brands[] = {"FreshToHome", "Licious", "BigBasket", "Reliance Fresh", "Urban Basket", "Daily Fresh", "Royal Choice", "Nature's Basket", "Spencer's", "Spar", "HyperCity", "Metro", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Britannia", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed"};
            return brands;
        }
        // 68. Mutton
        else if (ProductNames.equals("Mutton")) {
            String brands[] = {"Licious", "FreshToHome", "BigBasket", "Reliance Fresh", "Urban Basket", "Daily Fresh", "Royal Choice", "Nature's Basket", "Spencer's", "Spar", "HyperCity", "Metro", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Britannia", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed"};
            return brands;
        }
        // 69. Frozen Veggies
        else if (ProductNames.equals("Frozen Veggies")) {
            String brands[] = {"McCain", "Safal", "Yummiez", "Godrej", "Urban Basket", "Daily Fresh", "Royal Choice", "ITC Master Chef", "Amul", "Mother Dairy", "Nandini", "Heritage", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Epigamia"};
            return brands;
        }
        // 70. Ice Cream
        else if (ProductNames.equals("Ice Cream")) {
            String brands[] = {"Amul", "Kwalls", "Vadilal", "Havmor", "Mother Dairy", "Urban Basket", "Daily Fresh", "Royal Choice", "Arun", "Creambell", "Naturals", "Giani's", "Baskin Robbins", "Haagen-Dazs", "London Dairy", "Magnum", "Cornetto", "Chocobar", "Nandini", "Heritage", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior"};
            return brands;
        }
        // 71. Chips
        else if (ProductNames.equals("Chips")) {
            String brands[] = {"Lays", "Uncle Chips", "Pringles", "Bingo", "Haldiram's", "Urban Basket", "Daily Fresh", "Royal Choice", "Bikano", "Balaji", "Kurkure", "Doritos", "Cheetos", "Patanjali", "Too Yumm", "Crax", "Dukes", "Parle", "Britannia", "Sunfeast", "Priya Gold", "McVitie's", "Oreo", "Bourbon", "Hide & Seek", "Good Day", "Marie Gold", "Tiger", "Monaco", "Krack Jack", "Unibic", "Dukes", "Bector's", "Anmol", "Cremica", "Bisk Farm", "Yellow Diamond"};
            return brands;
        }
        // 72. Namkeen
        else if (ProductNames.equals("Namkeen")) {
            String brands[] = {"Haldiram's", "Bikano", "Bikanervala", "Balaji", "Urban Basket", "Daily Fresh", "Royal Choice", "Prabhuji", "Garden", "Lehar", "Bingo", "Kurkure", "Too Yumm", "Crax", "Patanjali", "Dukes", "Parle", "Britannia", "Sunfeast", "Anmol", "Cremica", "Bisk Farm", "Ganesh", "Gowardhan", "Keya", "Smith & Jones", "Ching's", "Mother's Recipe", "Nilon's", "Priya", "Sakthi", "Aachi", "Eastern", "MDH", "Everest", "Catch", "MTR"};
            return brands;
        }
        // 73. Popcorn
        else if (ProductNames.equals("Popcorn")) {
            String brands[] = {"Act II", "4700BC", "PVR Popcorn", "Urban Basket", "Daily Fresh", "Royal Choice", "Classic", "Caramel", "Cheese", "Butter", "Salted", "Spicy", "Tomato", "BBQ", "Magic Masala", "Sour Cream", "Onion", "Sweet Corn", "Peri Peri", "Jalapeno", "Golden Harvest", "Organic", "Vedaka", "Fortune", "Tata", "Aashirvaad", "Patanjali", "Reliance", "Big Bazaar", "Nature's Basket", "Spencer's", "Spar", "HyperCity", "Metro", "D-Mart", "Star Bazaar", "EasyDay"};
            return brands;
        }
        // 74. Chocolates
        else if (ProductNames.equals("Chocolates")) {
            String brands[] = {"Dairy Milk", "KitKat", "5 Star", "Perk", "Munch", "Urban Basket", "Daily Fresh", "Royal Choice", "Snickers", "Mars", "Twix", "Bounty", "Galaxy", "Ferrero Rocher", "Lindt", "Toblerone", "Hershey's", "Amul", "Bournville", "Silk", "Temptations", "Gems", "Milkybar", "Bar One", "LuvIt", "Nestle", "Cadbury", "Kinder Joy", "Fuse", "Nutties", "Eclairs", "Coffee Bite", "Kopiko", "Pulse", "Melody", "Mango Bite", "Kismi"};
            return brands;
        }
        // 75. Cookies
        else if (ProductNames.equals("Cookies")) {
            String brands[] = {"Unibic", "Good Day", "Hide & Seek", "Dark Fantasy", "Urban Basket", "Daily Fresh", "Royal Choice", "Britannia", "Sunfeast", "Parle", "McVitie's", "Oreo", "Bourbon", "Marie Gold", "Tiger", "Monaco", "Krack Jack", "Unibic", "Dukes", "Bector's", "Anmol", "Cremica", "Bisk Farm", "Haldiram's", "Patanjali", "Cadbury", "Lotus Biscoff", "Tiffany", "NutriChoice", "Jim Jam", "Happy Happy", "Nice", "Top", "Gluco", "Krunch", "Potaza", "Treat"};
            return brands;
        }
        // 76. Cake
        else if (ProductNames.equals("Cake")) {
            String brands[] = {"Britannia", "Winkies", "Monginis", "Bonn", "Urban Basket", "Daily Fresh", "Royal Choice", "Elite", "Haldiram's", "Bikano", "Patanjali", "Sunfeast", "Cremica", "Bisk Farm", "Anmol", "Dukes", "Parle", "Cadbury", "Nestle", "Amul", "Mother Dairy", "Heritage", "Nandini", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma"};
            return brands;
        }
        // 77. Muffins
        else if (ProductNames.equals("Muffins")) {
            String brands[] = {"Britannia", "Winkies", "Elite", "Bonn", "Urban Basket", "Daily Fresh", "Royal Choice", "Haldiram's", "Bikano", "Patanjali", "Sunfeast", "Cremica", "Bisk Farm", "Anmol", "Dukes", "Parle", "Cadbury", "Nestle", "Amul", "Mother Dairy", "Heritage", "Nandini", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed"};
            return brands;
        }
        // 78. Cream Wafers
        else if (ProductNames.equals("Cream Wafers")) {
            String brands[] = {"Dukes", "Pickwick", "Tiffany", "Nabati", "Urban Basket", "Daily Fresh", "Royal Choice", "Britannia", "Sunfeast", "Parle", "McVitie's", "Oreo", "Bourbon", "Hide & Seek", "Good Day", "Marie Gold", "Tiger", "Monaco", "Krack Jack", "Unibic", "Dukes", "Bector's", "Anmol", "Cremica", "Bisk Farm", "Haldiram's", "Patanjali", "Cadbury", "Jim Jam", "Happy Happy", "Nice", "Top", "Gluco", "Krunch", "Potaza", "Treat", "Loacker"};
            return brands;
        }
        // 79. Soft Drinks
        else if (ProductNames.equals("Soft Drinks")) {
            String brands[] = {"Coca-Cola", "Pepsi", "Thums Up", "Sprite", "Limca", "Urban Basket", "Daily Fresh", "Royal Choice", "Mountain Dew", "Fanta", "Mirinda", "7Up", "Appy Fizz", "Frooti", "Maaza", "Slice", "Minute Maid", "Coke Zero", "Diet Coke", "Pepsi Black", "Red Bull", "Monster", "Sting", "Cloud 9", "Ocean", "Coolberg", "Ginger Ale", "Tonic Water", "Jeera Soda", "Paper Boat Soda", "Lahori Zeera", "Sosyo", "Bovonto", "Bindu", "Catch Soda", "Bisleri Soda", "Kinley Soda"};
            return brands;
        }
        // 80. Energy Drinks
        else if (ProductNames.equals("Energy Drinks")) {
            String brands[] = {"Red Bull", "Monster", "Sting", "Cloud 9", "Ocean", "Urban Basket", "Daily Fresh", "Royal Choice", "Gatorade", "Enerzal", "Glucon-D", "Tang", "Rasna", "Tropicana", "Real", "Paper Boat", "B Natural", "Maaza", "Frooti", "Slice", "Minute Maid", "Appy Fizz", "Safal", "Patanjali", "Himalaya", "Organic India", "24 Mantra", "Raw Pressery", "Epigamia", "Coolberg", "Catch", "Rooh Afza", "Mapro", "Mala's", "Guruji", "Hitkary", "Ganesh"};
            return brands;
        }
        // 81. Liquid Detergent
        else if (ProductNames.equals("Liquid Detergent")) {
            String brands[] = {"Surf Excel Matic", "Ariel Matic", "Tide Matic", "Rin Liquid", "Urban Basket", "Daily Fresh", "Royal Choice", "Genteel", "Ezee", "Safe Wash", "Comfort", "Vanish", "Ujala", "Synergy", "Active Wheel", "More Light", "Sunshine", "Power Wash", "Super Wash", "Elite Wash", "Smart Wash", "Pro Wash", "Nature Wash", "Ocean Fresh", "Lemon Fresh", "Top Load", "Front Load", "Matic", "Patanjali", "Himalaya", "Mamaearth", "WOW", "Khadi", "Biotique", "Ayush", "Savlon", "Dettol"};
            return brands;
        }
        // 82. Fabric Conditioner
        else if (ProductNames.equals("Fabric Conditioner")) {
            String brands[] = {"Comfort", "Surf Excel", "Ariel", "Lenor", "Downy", "Urban Basket", "Daily Fresh", "Royal Choice", "Snuggle", "Gain", "Bounce", "Purex", "Woolite", "Method", "Seventh Generation", "Mrs. Meyer's", "Ecover", "Attitude", "Nellie's", "Molly's Suds", "Charlie's Soap", "Grab Green", "Better Life", "Babyganics", "Dreft", "All", "Arm & Hammer", "Persil", "Wisk", "Oxiclean", "Shout", "Resolve", "OxiClean", "Clorox", "Lysol", "Pine-Sol", "Mr. Clean"};
            return brands;
        }
        // 83. Kitchen Cleaner
        else if (ProductNames.equals("Kitchen Cleaner")) {
            String brands[] = {"Vim", "Cif", "Mr. Muscle", "Dettol", "Lizol", "Urban Basket", "Daily Fresh", "Royal Choice", "Colin", "Harpic", "Domex", "Savlon", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Cleanzo", "Sparkle", "Fairy", "Active", "Smart", "Elite", "Pro", "Ultra", "Super", "Nature", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "Ayush", "Strategi"};
            return brands;
        }
        // 84. Bathroom Cleaner
        else if (ProductNames.equals("Bathroom Cleaner")) {
            String brands[] = {"Harpic", "Domex", "Lizol", "Cif", "Mr. Muscle", "Urban Basket", "Daily Fresh", "Royal Choice", "Dettol", "Savlon", "Colin", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "Ayush", "Strategi", "Pax", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf Excel", "Wheel", "Rin"};
            return brands;
        }
        // 85. Mosquito Repellent
        else if (ProductNames.equals("Mosquito Repellent")) {
            String brands[] = {"GoodKnight", "All Out", "Mortein", "Maxo", "Comfort", "Urban Basket", "Daily Fresh", "Royal Choice", "Odomos", "Hit", "Baygon", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "Ayush", "Strategi", "Pax", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf Excel", "Wheel", "Rin"};
            return brands;
        }
        // 86. Air Freshener
        else if (ProductNames.equals("Air Freshener")) {
            String brands[] = {"Air Wick", "Ambi Pur", "Godrej Aer", "Odonil", "Urban Basket", "Daily Fresh", "Royal Choice", "Glade", "Febreze", "Renuzit", "Lysol", "Dettol", "Savlon", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "Ayush", "Strategi", "Pax", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf Excel"};
            return brands;
        }
        // 87. Garbage Bags
        else if (ProductNames.equals("Garbage Bags")) {
            String brands[] = {"Shalimar", "Presto", "Ecopack", "Modi", "Urban Basket", "Daily Fresh", "Royal Choice", "BigBazaar", "Reliance", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Smith"};
            return brands;
        }
        // 88. Kitchen Roll
        else if (ProductNames.equals("Kitchen Roll")) {
            String brands[] = {"Paseo", "Selpak", "Origami", "Dignity", "Urban Basket", "Daily Fresh", "Royal Choice", "Scott", "Kleenex", "Soft Touch", "Vinda", "Dettol", "Kimberly Clark", "BigBazaar", "Reliance", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep"};
            return brands;
        }
        // 89. Toilet Paper
        else if (ProductNames.equals("Toilet Paper")) {
            String brands[] = {"Paseo", "Selpak", "Origami", "Dignity", "Urban Basket", "Daily Fresh", "Royal Choice", "Scott", "Kleenex", "Soft Touch", "Vinda", "Dettol", "Kimberly Clark", "BigBazaar", "Reliance", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep"};
            return brands;
        }
        // 90. Medical Mask
        else if (ProductNames.equals("Medical Mask")) {
            String brands[] = {"3M", "Honeywell", "Venus", "Dettol", "Savlon", "Urban Basket", "Daily Fresh", "Royal Choice", "Wildcraft", "Jockey", "Peter England", "Louis Philippe", "Allen Solly", "Van Heusen", "Puma", "Adidas", "Nike", "Reebok", "Under Armour", "Skechers", "Levi's", "Wrangler", "Lee", "U.S. Polo", "Flying Machine", "Spykar", "Jack & Jones", "Only", "Vero Moda", "Zara", "H&M", "Forever 21", "Uniqlo", "Lifestyle", "Max", "Pantaloons", "Westside"};
            return brands;
        }
        // 91. Mens Face Cream
        else if (ProductNames.equals("Mens Face Cream")) {
            String brands[] = {"Fair & Handsome", "Garnier Men", "Nivea Men", "Pond's Men", "L'Oreal Men", "Urban Basket", "Daily Fresh", "Royal Choice", "Beardo", "Ustraa", "The Man Company", "Bombay Shaving Co", "LetsShave", "Park Avenue", "Wild Stone", "Denver", "Axe", "Set Wet", "He", "Yardley", "Old Spice", "Vi-John", "Vicco", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "Ayush", "Good Vibes", "Plum", "WishCare", "Minimalist", "The Derma Co", "Dot & Key"};
            return brands;
        }
        // 92. Mouthwash
        else if (ProductNames.equals("Mouthwash")) {
            String brands[] = {"Listerine", "Colgate Plax", "Pepsodent", "Oral-B", "Close Up", "Urban Basket", "Daily Fresh", "Royal Choice", "Himalaya HiOra", "Patanjali Dental Aurum", "Vicco Vajradanti", "Dabur Red", "Meswak", "Anchor", "Ajanta", "Vantej", "Glister", "Aquafresh", "Crest", "Sensodyne", "Amway", "Vestige", "Modicare", "Forever", "Herbalife", "Oriflame", "Avon", "Tupperware", "Listerine Fresh", "Fresh Mint", "Cool Mint", "Herbal Mint", "Total Care", "Gum Expert", "Sensitive Care", "Whitening"};
            return brands;
        }
        // 93. Hair Gel
        else if (ProductNames.equals("Hair Gel")) {
            String brands[] = {"Set Wet", "Enliven", "Gatsby", "Schwarzkopf Taft", "Park Avenue", "Urban Basket", "Daily Fresh", "Royal Choice", "Wild Stone", "Denver", "Axe", "He", "Yardley", "Old Spice", "Beardo", "Ustraa", "The Man Company", "Bombay Shaving Co", "LetsShave", "Nivea Men", "Garnier Men", "Pond's Men", "L'Oreal Men", "Dettol Men", "Lifebuoy Men", "Savlon Men", "Palmolive Men", "Santoor Men", "Dove Men", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "Ayush"};
            return brands;
        }
        // 94. Toothbrush
        else if (ProductNames.equals("Toothbrush")) {
            String brands[] = {"Oral-B", "Colgate", "Pepsodent", "Close Up", "Sensodyne", "Urban Basket", "Daily Fresh", "Royal Choice", "Ajanta", "Anchor", "Aquafresh", "Crest", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "Ayush", "Vicco", "Dabur", "Meswak", "Babool", "Vantej", "Glister", "Amway", "Vestige", "Modicare", "Forever", "Herbalife", "Oriflame", "Avon", "Tupperware", "Philips", "Panasonic", "Sony"};
            return brands;
        }
        // 95. Potato
        else if (ProductNames.equals("Potato")) {
            String brands[] = {"Farm Fresh", "Organic Tattva", "24 Mantra", "Vedaka", "Urban Basket", "Daily Fresh", "Royal Choice", "Reliance Fresh", "BigBazaar", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "MDH", "Everest", "Catch", "MTR"};
            return brands;
        }
        // 96. Apple
        else if (ProductNames.equals("Apple")) {
            String brands[] = {"Kinnaur", "Shimla", "Kashmiri", "Washington", "Fuji", "Urban Basket", "Daily Fresh", "Royal Choice", "Gala", "Granny Smith", "Ambri", "Golden Delicious", "Red Delicious", "Royal Gala", "Honeycrisp", "Pink Lady", "Jazz", "Envy", "Pacific Rose", "Zari", "Ariane", "Belchard", "Braeburn", "Cameo", "Cortland", "Empire", "Fortune", "Idared", "Jonagold", "Liberty", "Mutsu", "Northern Spy", "Pippin", "Rome Beauty", "Stayman", "Winesap", "York"};
            return brands;
        }
        // 97. Banana
        else if (ProductNames.equals("Banana")) {
            String brands[] = {"Robusta", "Yelakki", "Nendran", "Poovan", "Red Banana", "Urban Basket", "Daily Fresh", "Royal Choice", "Rasthali", "Karpooravalli", "Monthan", "Peyan", "Virupakshi", "Sirumalai", "Grand Naine", "Musa Cavendishi", "Dwarf Cavendish", "Giant Cavendish", "Pisang Mas", "Pisang Raja", "Pisang Awak", "Pisang Berangan", "Pisang Tanduk", "Pisang Nipah", "Pisang Kapas", "Pisang Abu", "Pisang Susu", "Pisang Rastali", "Pisang Embun", "Pisang Lemak", "Pisang Masak", "Pisang Kelat", "Pisang Masak Hijau", "Pisang Bunga", "Pisang Seribu", "Pisang Kari", "Pisang Udang"};
            return brands;
        }
        // 98. Orange
        else if (ProductNames.equals("Orange")) {
            String brands[] = {"Nagpur", "Kinnow", "Valencia", "Navel", "Blood Orange", "Urban Basket", "Daily Fresh", "Royal Choice", "Mandarin", "Tangerine", "Clementine", "Satsuma", "Jaffa", "Seville", "Bergamot", "Chinotto", "Cara Cara", "Hamlin", "Pineapple Orange", "Ruby", "Salustiana", "Shamouti", "Tarocco", "Washington Navel", "Dream Navel", "Late Navel", "Lane Late", "Navelina", "Newhall", "Rohde Navel", "Skaggs Bonanza", "Tulegold", "Zesto", "Fukumoto", "Barnfield", "Chislett", "Powell"};
            return brands;
        }
        // 99. Mango
        else if (ProductNames.equals("Mango")) {
            String brands[] = {"Alphonso", "Badami", "Chausa", "Dasheri", "Langra", "Urban Basket", "Daily Fresh", "Royal Choice", "Kesar", "Totapuri", "Banganapalli", "Safeda", "Himsagar", "Amrapali", "Mallika", "Ratnagiri", "Devgad", "Sindhu", "Pairi", "Mankurad", "Gulab Khas", "Vanraj", "Zardalu", "Fazli", "Neelam", "Raspuri", "Mulgoba", "Imampasand", "Banglori", "Rumani", "Kishan Bhog", "Janardhan", "Suvarnarekha", "Bambai", "Samar Bahisht", "Suka", "Rataul"};
            return brands;
        }
        // 100. Dry Ginger
        else if (ProductNames.equals("Dry Ginger")) {
            String brands[] = {"Catch", "MDH", "Everest", "Ramdev", "Sakthi", "Urban Basket", "Daily Fresh", "Royal Choice", "Aachi", "Eastern", "Tata Sampann", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Urban Platter", "Organic India", "24 Mantra", "Patanjali", "Nilon's", "Vikas", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "MTR", "Eastern Spice", "Aachi Spice", "Sakthi Spice", "Ramdev Masala", "Sunrise Masala", "Suhana Masala"};
            return brands;
        }
        // 101. Turmeric Powder
        else if (ProductNames.equals("Turmeric Powder")) {
            String brands[] = {"Tata Sampann", "Everest", "MDH", "Catch", "MTR", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Aashirvaad", "Fortune", "Vedaka", "Organic Tattva", "24 Mantra", "Ramdev", "Sakthi", "Aachi", "Eastern", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Urban Platter", "Organic India", "Nilon's", "Vikas", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "Eastern Spice", "Aachi Masala"};
            return brands;
        }
        // 102. Almonds
        else if (ProductNames.equals("Almonds")) {
            String brands[] = {"Happilo", "Farmley", "Tulsi", "Nutraj", "Urban Basket", "Daily Fresh", "Royal Choice", "California Almonds", "Vedaka", "Solimo", "Tata Sampann", "Organic Tattva", "24 Mantra", "Urban Platter", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Borges", "Del Monte", "Keya Nut", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi"};
            return brands;
        }
        // 103. Cashews
        else if (ProductNames.equals("Cashews")) {
            String brands[] = {"Happilo", "Farmley", "Tulsi", "Nutraj", "Urban Basket", "Daily Fresh", "Royal Choice", "W240 Cashews", "Vedaka", "Solimo", "Tata Sampann", "Organic Tattva", "24 Mantra", "Urban Platter", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Borges", "Del Monte", "Keya Nut", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi"};
            return brands;
        }
        // 104. Walnuts
        else if (ProductNames.equals("Walnuts")) {
            String brands[] = {"Happilo", "Farmley", "Tulsi", "Nutraj", "Urban Basket", "Daily Fresh", "Royal Choice", "Chilean Walnuts", "Vedaka", "Solimo", "Tata Sampann", "Organic Tattva", "24 Mantra", "Urban Platter", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Borges", "Del Monte", "Keya Nut", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi"};
            return brands;
        }
        // 105. Raisins
        else if (ProductNames.equals("Raisins")) {
            String brands[] = {"Happilo", "Farmley", "Tulsi", "Nutraj", "Urban Basket", "Daily Fresh", "Royal Choice", "Black Raisins", "Vedaka", "Solimo", "Tata Sampann", "Organic Tattva", "24 Mantra", "Urban Platter", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Borges", "Del Monte", "Keya Nut", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi"};
            return brands;
        }
        // 106. Dates
        else if (ProductNames.equals("Dates")) {
            String brands[] = {"Happilo", "Farmley", "Tulsi", "Nutraj", "Urban Basket", "Daily Fresh", "Royal Choice", "Kimia Dates", "Vedaka", "Solimo", "Tata Sampann", "Organic Tattva", "24 Mantra", "Urban Platter", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Borges", "Del Monte", "Keya Nut", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi"};
            return brands;
        }
        // 107. Ragi
        else if (ProductNames.equals("Ragi")) {
            String brands[] = {"Soulfull", "Manna", "24 Mantra", "Organic Tattva", "Vedaka", "Urban Basket", "Daily Fresh", "Royal Choice", "True Elements", "Patanjali", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "MDH", "Everest", "Catch", "MTR", "Ramdev", "Sakthi", "Aachi", "Eastern", "Pushp", "Goldiee", "Rakesh", "Cookme"};
            return brands;
        }
        // 108. Papad
        else if (ProductNames.equals("Papad")) {
            String brands[] = {"Lijjat", "Mother's Recipe", "Bikano", "Haldiram's", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Ganesh", "Gowardhan", "Keya", "Smith & Jones", "Ching's", "Nilon's", "Priya", "Sakthi", "Aachi", "Eastern", "MDH", "Everest", "Catch", "MTR", "Badshah", "Ramdev", "Sunrise", "Suhana", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "MTR Masala", "Eastern Masala", "Aachi Papad", "Sakthi Papad", "Lijjat Special", "Mother's Special"};
            return brands;
        }
        // 109. Vinegar
        else if (ProductNames.equals("Vinegar")) {
            String brands[] = {"Del Monte", "Dr. Oetker", "American Garden", "Weikfield", "Urban Basket", "Daily Fresh", "Royal Choice", "Ching's", "Smith & Jones", "Heinz", "Borges", "Figaro", "Bertolli", "Leonardo", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf Excel", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra", "Super Vinegar", "Nature Vinegar"};
            return brands;
        }
        // 110. Soya Sauce
        else if (ProductNames.equals("Soya Sauce")) {
            String brands[] = {"Ching's", "Smith & Jones", "Veeba", "FunFoods", "Lee Kum Kee", "Urban Basket", "Daily Fresh", "Royal Choice", "Kikkoman", "American Garden", "Del Monte", "Heinz", "Borges", "Figaro", "Bertolli", "Leonardo", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf Excel", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra"};
            return brands;
        }
        // 111. Chili Sauce
        else if (ProductNames.equals("Chili Sauce")) {
            String brands[] = {"Ching's", "Smith & Jones", "Veeba", "FunFoods", "Del Monte", "Urban Basket", "Daily Fresh", "Royal Choice", "Maggi", "Kissan", "Heinz", "Borges", "Figaro", "Bertolli", "Leonardo", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf Excel", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra", "Super Chili", "Nature Chili"};
            return brands;
        }
        // 112. Pasta Sauce
        else if (ProductNames.equals("Pasta Sauce")) {
            String brands[] = {"Veeba", "FunFoods", "Barilla", "Del Monte", "Borges", "Urban Basket", "Daily Fresh", "Royal Choice", "Wingreens", "Ragu", "Prego", "Heinz", "Maggi", "Kissan", "Patanjali", "Amul", "Mother Dairy", "Britannia", "Nandini", "Heritage", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Elite", "Vedaka", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley"};
            return brands;
        }
        // 113. Olive Oil
        else if (ProductNames.equals("Olive Oil")) {
            String brands[] = {"Figaro", "Borges", "Del Monte", "Leonardo", "Bertolli", "Urban Basket", "Daily Fresh", "Royal Choice", "Disano", "Oleev", "Hudson", "Patanjali", "Saffola", "Fortune", "Dhara", "Sweekar", "Sundrop", "Dalda", "Emami", "Engine", "Ruchi", "Gemini", "Nature Fresh", "Sunrich", "Priya", "Gold Winner", "Freedom", "Idhayam", "VVD", "Anik", "Ankur", "Tez", "Gagan", "Gowardhan", "KTC", "Parachute", "Kl7"};
            return brands;
        }
        // 114. Mustard Oil
        else if (ProductNames.equals("Mustard Oil")) {
            String brands[] = {"Fortune", "Engine", "Dhara", "Tez", "Patanjali", "Urban Basket", "Daily Fresh", "Royal Choice", "Dalda", "Emami", "Ruchi", "Gemini", "Nature Fresh", "Sunrich", "Priya", "Gold Winner", "Freedom", "Idhayam", "VVD", "Anik", "Ankur", "Gagan", "Gowardhan", "KTC", "Parachute", "Kl7", "Borges", "Del Monte", "Leonardo", "Bertolli", "Figaro", "Oleev", "Hudson", "Nandini", "Heritage", "Amul", "Mother Dairy"};
            return brands;
        }
        // 115. Sunflower Oil
        else if (ProductNames.equals("Sunflower Oil")) {
            String brands[] = {"Fortune", "Sunrich", "Sundrop", "Gemini", "Freedom", "Urban Basket", "Daily Fresh", "Royal Choice", "Gold Winner", "Priya", "Saffola", "Dhara", "Sweekar", "Dalda", "Emami", "Engine", "Patanjali", "Ruchi", "Nature Fresh", "Idhayam", "VVD", "Anik", "Ankur", "Tez", "Gagan", "Gowardhan", "KTC", "Parachute", "Kl7", "Borges", "Del Monte", "Leonardo", "Bertolli", "Figaro", "Oleev", "Hudson", "Nandini"};
            return brands;
        }
        // 116. Rice Bran Oil
        else if (ProductNames.equals("Rice Bran Oil")) {
            String brands[] = {"Fortune", "Saffola", "Oleev", "Freedom", "Urban Basket", "Daily Fresh", "Royal Choice", "Sundrop", "Dhara", "Sweekar", "Dalda", "Emami", "Engine", "Patanjali", "Ruchi", "Gemini", "Nature Fresh", "Sunrich", "Priya", "Gold Winner", "Idhayam", "VVD", "Anik", "Ankur", "Tez", "Gagan", "Gowardhan", "KTC", "Parachute", "Kl7", "Borges", "Del Monte", "Leonardo", "Bertolli", "Figaro", "Hudson", "Nandini"};
            return brands;
        }
        // 117. Peanut Oil
        else if (ProductNames.equals("Peanut Oil")) {
            String brands[] = {"Fortune", "Dhara", "Dalda", "Patanjali", "Urban Basket", "Daily Fresh", "Royal Choice", "Saffola", "Sweekar", "Sundrop", "Emami", "Engine", "Ruchi", "Gemini", "Nature Fresh", "Sunrich", "Priya", "Gold Winner", "Freedom", "Idhayam", "VVD", "Anik", "Ankur", "Tez", "Gagan", "Gowardhan", "KTC", "Parachute", "Kl7", "Borges", "Del Monte", "Leonardo", "Bertolli", "Figaro", "Oleev", "Hudson", "Nandini"};
            return brands;
        }
        // 118. Roasted Nuts
        else if (ProductNames.equals("Roasted Nuts")) {
            String brands[] = {"Happilo", "Farmley", "Tulsi", "Nutraj", "Urban Basket", "Daily Fresh", "Royal Choice", "Roasted Almonds", "Roasted Cashews", "Roasted Pista", "Vedaka", "Solimo", "Tata Sampann", "Organic Tattva", "24 Mantra", "Urban Platter", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Borges", "Del Monte", "Keya Nut", "Smith", "Ching's", "Mother's", "Nilon's", "Priya"};
            return brands;
        }
        // 119. Microwave
        else if (ProductNames.equals("Microwave")) {
            String brands[] = {"LG", "Samsung", "Panasonic", "IFB", "Whirlpool", "Urban Basket", "Daily Fresh", "Royal Choice", "Bajaj", "Prestige", "Pigeon", "Butterfly", "Philips", "Sujata", "Usha", "Morphy Richards", "Godrej", "Haier", "Bosch", "Siemens", "Kenstar", "Kelvinator", "Videocon", "Onida", "Sony", "Sharp", "Toshiba", "Mitashi", "Sansui", "Lloyd", "TCL", "Hisense", "BPL", "Voltas", "Croma", "Intex", "Reliance"};
            return brands;
        }
        // 120. Refrigerator
        else if (ProductNames.equals("Refrigerator")) {
            String brands[] = {"Samsung", "LG", "Whirlpool", "Haier", "Godrej", "Urban Basket", "Daily Fresh", "Royal Choice", "Panasonic", "Hitachi", "Bosch", "Siemens", "Kelvinator", "Videocon", "Onida", "Sony", "Sharp", "Toshiba", "Mitashi", "Sansui", "Lloyd", "TCL", "Hisense", "BPL", "Voltas", "Croma", "Intex", "Reliance", "IFB", "Kenstar", "Liebherr", "Electrolux", "Midea", "V-Guard", "Amul", "Mother Dairy", "Heritage"};
            return brands;
        }
        // 121. Washing Machine
        else if (ProductNames.equals("Washing Machine")) {
            String brands[] = {"LG", "Samsung", "IFB", "Whirlpool", "Bosch", "Urban Basket", "Daily Fresh", "Royal Choice", "Panasonic", "Haier", "Godrej", "Siemens", "Kelvinator", "Videocon", "Onida", "Sony", "Sharp", "Toshiba", "Mitashi", "Sansui", "Lloyd", "TCL", "Hisense", "BPL", "Voltas", "Croma", "Intex", "Reliance", "Kenstar", "Electrolux", "Midea", "V-Guard", "MarQ", "Galanz", "Beko", "Candy", "Daikin"};
            return brands;
        }
        // 122. Air Conditioner
        else if (ProductNames.equals("Air Conditioner")) {
            String brands[] = {"Voltas", "Daikin", "LG", "Samsung", "Blue Star", "Urban Basket", "Daily Fresh", "Royal Choice", "Hitachi", "Lloyd", "Panasonic", "Haier", "Whirlpool", "Godrej", "Mitsubishi", "O General", "Carrier", "Toshiba", "Sharp", "Sony", "Onida", "Videocon", "Sansui", "Mitashi", "TCL", "Hisense", "BPL", "Croma", "Intex", "Reliance", "Kenstar", "Kelvinator", "IFB", "Siemens", "Bosch", "Midea", "V-Guard"};
            return brands;
        }
        // 123. Television
        else if (ProductNames.equals("Television")) {
            String brands[] = {"Sony", "Samsung", "LG", "MI", "OnePlus", "Urban Basket", "Daily Fresh", "Royal Choice", "TCL", "Hisense", "Lloyd", "Panasonic", "Haier", "Vu", "Onida", "Sansui", "Mitashi", "BPL", "TCL Mobile", "Hisense TV", "Intex", "Reliance", "Croma", "Videocon", "Micromax", "Thomson", "Kodak", "Blaupunkt", "Toshiba", "Sharp", "Philips", "Akai", "Sanyo", "JVC", "Motorola", "Realme", "Nokia"};
            return brands;
        }
        // 124. Laptop
        else if (ProductNames.equals("Laptop")) {
            String brands[] = {"HP", "Dell", "Lenovo", "Apple", "Asus", "Urban Basket", "Daily Fresh", "Royal Choice", "Acer", "MSI", "Microsoft", "Samsung", "Sony", "Toshiba", "Fujitsu", "Panasonic", "Xiaomi", "Realme", "Huawei", "Honor", "Lava", "Micromax", "iBall", "Avita", "Chuwi", "Vaio", "Razer", "Gigabyte", "Alienware", "Infinix", "Nokia", "Google", "LG", "Smart Laptop", "Elite Laptop", "Pro Laptop", "Ultra Laptop"};
            return brands;
        }
        // 125. Mobile Phone
        else if (ProductNames.equals("Mobile Phone")) {
            String brands[] = {"Samsung", "Apple", "Xiaomi", "Vivo", "Oppo", "Urban Basket", "Daily Fresh", "Royal Choice", "OnePlus", "Realme", "Motorola", "Google", "Nokia", "Huawei", "Honor", "Lava", "Micromax", "iBall", "Infinix", "Tecno", "Itel", "Sony", "LG", "Asus", "Lenovo", "ZTE", "Meizu", "BlackBerry", "HTC", "Panasonic", "Sharp", "Toshiba", "Philips", "Black Shark", "Lava Mobiles", "Karbonn", "Spice"};
            return brands;
        }
        // 126. Tablet
        else if (ProductNames.equals("Tablet")) {
            String brands[] = {"Apple iPad", "Samsung Galaxy Tab", "Lenovo Tab", "Xiaomi Pad", "Realme Pad", "Urban Basket", "Daily Fresh", "Royal Choice", "Amazon Fire", "Microsoft Surface", "Huawei MatePad", "Honor Pad", "Nokia T20", "Motorola Tab", "Lava Magnum", "Micromax Canvas", "iBall Slide", "Digiflip", "Panasonic Toughpad", "Sony Xperia Tablet", "Asus ZenPad", "HP ElitePad", "Dell Venue", "Acer Iconia", "Toshiba Excite", "LG G Pad", "Google Pixel C", "ZTE Grand", "Huawei MediaPad", "Alcatel OneTouch", "Swipe", "Intex", "Datawind", "HCL", "Wipro", "Zen", "Celkon"};
            return brands;
        }
        // 127. Headphones
        else if (ProductNames.equals("Headphones")) {
            String brands[] = {"Sony", "JBL", "Bose", "Sennheiser", "Boat", "Urban Basket", "Daily Fresh", "Royal Choice", "Skullcandy", "Audio-Technica", "Beats", "Apple", "Samsung", "MI", "OnePlus", "Realme", "Noise", "Boult", "pTron", "Mivi", "Zebronics", "iBall", "Philips", "Panasonic", "Logitech", "Razer", "SteelSeries", "HyperX", "Corsair", "Creative", "Beyerdynamic", "AKG", "Marshall", "Jabber", "Plantronics", "Anker", "Soundcore"};
            return brands;
        }
        // 128. Smart Watch
        else if (ProductNames.equals("Smart Watch")) {
            String brands[] = {"Apple Watch", "Samsung Galaxy Watch", "Fossil", "Noise", "Boat", "Urban Basket", "Daily Fresh", "Royal Choice", "Amazfit", "Garmin", "Fitbit", "MI", "OnePlus", "Realme", "Fastrack", "Titan", "Casio", "Timex", "Huawei", "Honor", "Fire-Boltt", "Boult", "pTron", "Mivi", "Zebronics", "iBall", "Ambrane", "Portronics", "Hammer", "Crossbeats", "Pebble", "Gizmore", "Maxima", "Sonata", "Helix", "BeatXP", "Tag Watch"};
            return brands;
        }
        // 129. Power Bank
        else if (ProductNames.equals("Power Bank")) {
            String brands[] = {"Ambrane", "MI", "Realme", "Boat", "Philips", "Urban Basket", "Daily Fresh", "Royal Choice", "Samsung", "Apple", "OnePlus", "Anker", "Portronics", "Syska", "Zebronics", "iBall", "Ambrane Power", "Croma", "Duracell", "Energizer", "Intex", "Lapguard", "Mivi", "Noise", "Orao", "Pebble", "pTron", "RAVPower", "Stuffcool", "Ubon", "UrBN", "V-Guard", "Xiaomi", "Zinq", "AmazonBasics", "Callmate", "ERD"};
            return brands;
        }
        // 130. Printer
        else if (ProductNames.equals("Printer")) {
            String brands[] = {"HP", "Canon", "Epson", "Brother", "Samsung", "Urban Basket", "Daily Fresh", "Royal Choice", "Lexmark", "Ricoh", "Xerox", "Kyocera", "Konica Minolta", "Panasonic", "Dell", "Toshiba", "Fujifilm", "Sharp", "OKI", "Zebra", "Kodak", "Polaroid", "Fujitsu", "Honeywell", "Dymo", "Casio", "Seiko", "Citizen", "TSC", "Godex", "Argox", "Postek", "Gainscha", "Sato", "Intermec", "Datamax", "Bixolon"};
            return brands;
        }

        // 131. Backpack
        else if (ProductNames.equals("Backpack")) {
            String brands[] = {"American Tourister", "Skybags", "Wildcraft", "Safari", "Aristocrat", "Urban Basket", "Daily Fresh", "Royal Choice", "VIP", "Samsonite", "Tommy Hilfiger", "Puma", "Adidas", "Nike", "Reebok", "Under Armour", "Skechers", "Levi's", "Wrangler", "Lee", "U.S. Polo", "Flying Machine", "Spykar", "Jack & Jones", "Only", "Vero Moda", "Zara", "H&M", "Forever 21", "Uniqlo", "Lifestyle", "Max", "Pantaloons", "Westside", "F Gear", "Fastrack", "Trawoc"};
            return brands;
        }
        // 132. Analog Watch
        else if (ProductNames.equals("Analog Watch")) {
            String brands[] = {"Titan", "Fastrack", "Casio", "Timex", "Sonata", "Urban Basket", "Daily Fresh", "Royal Choice", "Fossil", "Michael Kors", "Guess", "Tommy Hilfiger", "Daniel Wellington", "Seiko", "Citizen", "Tissot", "Rolex", "Omega", "Tag Heuer", "Longines", "Rado", "Hublot", "Cartier", "Bvlgari", "Montblanc", "Patek Philippe", "Audemars Piguet", "Vacheron Constantin", "Chopard", "IWC", "Breitling", "Panerai", "Jaeger-LeCoultre", "Piaget", "Zenith", "Blancpain", "Ulysse Nardin"};
            return brands;
        }
        // 133. Wallet
        else if (ProductNames.equals("Wallet")) {
            String brands[] = {"Wildhorn", "Baggit", "Lavi", "Caprese", "Titan", "Urban Basket", "Daily Fresh", "Royal Choice", "Hidesign", "Tommy Hilfiger", "Puma", "Adidas", "Nike", "Reebok", "Under Armour", "Skechers", "Levi's", "Wrangler", "Lee", "U.S. Polo", "Flying Machine", "Spykar", "Jack & Jones", "Only", "Vero Moda", "Zara", "H&M", "Forever 21", "Uniqlo", "Lifestyle", "Max", "Pantaloons", "Westside", "Peter England", "Louis Philippe", "Allen Solly"};
            return brands;
        }
        // 134. Sunglasses
        else if (ProductNames.equals("Sunglasses")) {
            String brands[] = {"Ray-Ban", "Oakley", "Fastrack", "Titan", "Vincent Chase", "Urban Basket", "Daily Fresh", "Royal Choice", "Lenskart", "Prada", "Gucci", "Burberry", "Versace", "Dior", "Chanel", "Armani", "Tom Ford", "Carrera", "Police", "Vogue", "Arnette", "Maui Jim", "Persol", "Fossil", "Michael Kors", "Guess", "Tommy Hilfiger", "Adidas", "Nike", "Puma", "Reebok", "Under Armour", "Skechers", "Levi's", "Wrangler", "Lee", "U.S. Polo"};
            return brands;
        }
        // 135. Raincoat
        else if (ProductNames.equals("Raincoat")) {
            String brands[] = {"Duckback", "Wildcraft", "Zeel", "Skybags", "Safari", "Urban Basket", "Daily Fresh", "Royal Choice", "Adidas", "Nike", "Puma", "Reebok", "Under Armour", "Skechers", "Levi's", "Wrangler", "Lee", "U.S. Polo", "Flying Machine", "Spykar", "Jack & Jones", "Only", "Vero Moda", "Zara", "H&M", "Forever 21", "Uniqlo", "Lifestyle", "Max", "Pantaloons", "Westside", "F Gear", "Fastrack", "Trawoc", "Columbia", "The North Face", "Patagonia"};
            return brands;
        }
        // 136. Torch
        else if (ProductNames.equals("Torch")) {
            String brands[] = {"Eveready", "Duracell", "Nippo", "Panasonic", "Geep", "Urban Basket", "Daily Fresh", "Royal Choice", "Philips", "Havells", "Syska", "Bajaj", "Usha", "Orient", "Crompton", "Polycab", "Wipro", "Anchor", "Luminous", "Microtek", "Exide", "Amaron", "V-Guard", "Livguard", "Okaya", "Su-Kam", "Genus", "Hbl", "Base", "Southern", "Power", "Standard", "Finolex", "Kevaline", "Rock", "Sun Light", "Moon Light"};
            return brands;
        }
        // 137. Batteries
        else if (ProductNames.equals("Batteries")) {
            String brands[] = {"Duracell", "Eveready", "Nippo", "Panasonic", "Sony", "Urban Basket", "Daily Fresh", "Royal Choice", "Energizer", "AmazonBasics", "Envie", "Powercell", "Toshiba", "Fujitsu", "GP", "Maxell", "Varta", "Rayovac", "Kodak", "Mitsubishi", "Renata", "Tadiran", "Saft", "Ultralife", "Hoppecke", "Fiamm", "Yuasa", "Rocket", "Global", "Solite", "Hankook", "Delkor", "Atlas", "Sebang", "Exide", "Amaron", "Tata"};
            return brands;
        }
        // 138. Yogurt
        else if (ProductNames.equals("Yogurt")) {
            String brands[] = {"Amul", "Mother Dairy", "Epigamia", "Nandini", "Heritage", "Urban Basket", "Daily Fresh", "Royal Choice", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Nestle", "Danone", "Yakult", "Baskin", "Walls"};
            return brands;
        }
        // 139. Frozen Pizza
        else if (ProductNames.equals("Frozen Pizza")) {
            String brands[] = {"Dr. Oetker", "McCain", "Yummiez", "ITC Master Chef", "Amul", "Urban Basket", "Daily Fresh", "Royal Choice", "Go Pizza", "Del Monte", "Sumeru", "Buffet", "Vezlay", "Pizza Kraft", "Prasuma", "Godrej", "Safal", "Heritage", "Nandini", "Mother Dairy", "Britannia", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed"};
            return brands;
        }
        // 140. Dog Food
        else if (ProductNames.equals("Dog Food")) {
            String brands[] = {"Pedigree", "Royal Canin", "Drools", "Purepet", "Himalaya", "Urban Basket", "Daily Fresh", "Royal Choice", "Meat Up", "Farmina", "Acana", "Orijen", "Arden Grange", "Puppy Love", "Chappi", "Iams", "Eukanuba", "Purina", "Hills Science", "Blue Buffalo", "Nutro", "Wellness", "Merrick", "Taste of the Wild", "Canidae", "Solid Gold", "Halo", "Newman's Own", "Natural Balance", "Wag", "Solimo Pet", "Heads Up", "Pet Sante", "Wiggles", "Captain Zack", "Bark out Loud", "Dogsee"};
            return brands;
        }

        // 141. Cat Food
        else if (ProductNames.equals("Cat Food")) {
            String brands[] = {"Whiskas", "Royal Canin", "Drools", "Purepet", "Me-O", "Urban Basket", "Daily Fresh", "Royal Choice", "Sheba", "Farmina", "Acana", "Orijen", "Arden Grange", "Purina", "Iams", "Hills Science", "Blue Buffalo", "Nutro", "Wellness", "Merrick", "Taste of the Wild", "Canidae", "Solid Gold", "Halo", "Newman's Own", "Natural Balance", "Wag", "Solimo Pet", "Heads Up", "Pet Sante", "Wiggles", "Captain Zack", "Bark out Loud", "Kit Cat", "Feline", "Temptations", "Felix"};
            return brands;
        }
        // 142. Baking Soda
        else if (ProductNames.equals("Baking Soda")) {
            String brands[] = {"Weikfield", "Blue Bird", "Rex", "Patanjali", "Tata", "Urban Basket", "Daily Fresh", "Royal Choice", "Urban Platter", "Vedaka", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi", "Aachi", "Eastern", "MDH"};
            return brands;
        }
        // 143. Baking Powder
        else if (ProductNames.equals("Baking Powder")) {
            String brands[] = {"Weikfield", "Blue Bird", "Rex", "Patanjali", "Tata", "Urban Basket", "Daily Fresh", "Royal Choice", "Urban Platter", "Vedaka", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi", "Aachi", "Eastern", "MDH"};
            return brands;
        }
        // 144. Cocoa Powder
        else if (ProductNames.equals("Cocoa Powder")) {
            String brands[] = {"Cadbury", "Hershey's", "Weikfield", "Blue Bird", "Urban Platter", "Urban Basket", "Daily Fresh", "Royal Choice", "Nestle", "Amul", "Patanjali", "Himalaya", "Organic India", "24 Mantra", "Vedaka", "Elite", "Heritage", "Nandini", "Mother Dairy", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Smith", "Ching's", "Mother's"};
            return brands;
        }
        // 145. Custard Powder
        else if (ProductNames.equals("Custard Powder")) {
            String brands[] = {"Weikfield", "Blue Bird", "Rex", "Patanjali", "Brown & Polson", "Urban Basket", "Daily Fresh", "Royal Choice", "Urban Platter", "Vedaka", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi", "Aachi", "Eastern", "MDH"};
            return brands;
        }
        // 146. Jelly Mix
        else if (ProductNames.equals("Jelly Mix")) {
            String brands[] = {"Weikfield", "Blue Bird", "Rex", "Patanjali", "Urban Platter", "Urban Basket", "Daily Fresh", "Royal Choice", "Alsa", "Royal", "Jell-O", "Kraft", "Nestle", "Amul", "Mother Dairy", "Heritage", "Nandini", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers"};
            return brands;
        }
        // 147. Corn Flour
        else if (ProductNames.equals("Corn Flour")) {
            String brands[] = {"Weikfield", "Blue Bird", "Rex", "Patanjali", "Tata", "Urban Basket", "Daily Fresh", "Royal Choice", "Urban Platter", "Vedaka", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Smith", "Ching's", "Mother's", "Nilon's", "Priya", "Sakthi", "Aachi", "Eastern", "MDH"};
            return brands;
        }
        // 148. Soya Flour
        else if (ProductNames.equals("Soya Flour")) {
            String brands[] = {"Nutrela", "24 Mantra", "Organic Tattva", "Vedaka", "Urban Basket", "Daily Fresh", "Royal Choice", "Urban Platter", "Patanjali", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "MDH", "Everest", "Catch", "MTR", "Ramdev", "Sakthi", "Aachi", "Eastern", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise"};
            return brands;
        }
        // 149. Besan
        else if (ProductNames.equals("Besan")) {
            String brands[] = {"Fortune", "Aashirvaad", "Rajdhani", "Shakti Bhog", "Tata Sampann", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Vedaka", "Organic Tattva", "24 Mantra", "Urban Platter", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "MDH", "Everest", "Catch", "MTR", "Ramdev", "Sakthi", "Aachi", "Eastern", "Pushp"};
            return brands;
        }
        // 150. Maida
        else if (ProductNames.equals("Maida")) {
            String brands[] = {"Fortune", "Aashirvaad", "Rajdhani", "Shakti Bhog", "Annapurna", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Nature Fresh", "Silver Coin", "Sujata", "Lal Qilla", "Elite", "24 Mantra", "Organic Tattva", "Vedaka", "True Elements", "P Mark", "Parampara", "Taste for Life", "Safe Harvest", "Manna", "NutroActive", "Jiwa", "Agrofresh", "Aura", "Tenali Double", "Nandini", "Heritage", "Amul", "Gowardhan", "MP Flour", "Super Maida", "Pro Maida", "Ultra Maida", "Smart Maida"};
            return brands;
        }

        // 151. Poha (Beaten Rice)
        else if (ProductNames.equals("Poha")) {
            String brands[] = {"Tata Sampann", "Fortune", "Aashirvaad", "Rajdhani", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Elite", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "MDH", "Everest", "Catch", "MTR", "Bansi"};
            return brands;
        }
        // 152. Murmura (Puffed Rice)
        else if (ProductNames.equals("Murmura")) {
            String brands[] = {"Urban Platter", "Vedaka", "Patanjali", "Rajdhani", "Urban Basket", "Daily Fresh", "Royal Choice", "Aashirvaad", "Fortune", "Elite", "Heritage", "Nandini", "Amul", "Mother Dairy", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "MDH", "Everest", "Catch", "MTR", "Sujata"};
            return brands;
        }
        // 153. Daliya (Broken Wheat)
        else if (ProductNames.equals("Daliya")) {
            String brands[] = {"Aashirvaad", "Fortune", "Rajdhani", "Shakti Bhog", "Patanjali", "Urban Basket", "Daily Fresh", "Royal Choice", "Nature Fresh", "Silver Coin", "Sujata", "Elite", "24 Mantra", "Organic Tattva", "Vedaka", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "MDH", "Everest", "Catch", "MTR", "Pillsbury"};
            return brands;
        }
        // 154. Jaggery
        else if (ProductNames.equals("Jaggery")) {
            String brands[] = {"Organic Tattva", "24 Mantra", "Vedaka", "Urban Platter", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "MDH", "Everest", "Catch", "MTR", "Ramdev", "Sakthi", "Aachi", "Eastern", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana"};
            return brands;
        }
        // 155. Tamarind
        else if (ProductNames.equals("Tamarind")) {
            String brands[] = {"Urban Platter", "Vedaka", "Patanjali", "Urban Basket", "Daily Fresh", "Royal Choice", "MTR", "Aachi", "Sakthi", "Eastern", "Tata Sampann", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Organic India", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya Tamarind"};
            return brands;
        }
        // 156. Fenugreek Seeds
        else if (ProductNames.equals("Fenugreek Seeds")) {
            String brands[] = {"Catch", "MDH", "Everest", "Ramdev", "Sakthi", "Urban Basket", "Daily Fresh", "Royal Choice", "Aachi", "Eastern", "Tata Sampann", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Urban Platter", "Organic India", "24 Mantra", "Patanjali", "Nilon's", "Vikas", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "MTR", "Eastern Spice", "Aachi Seeds", "Sakthi Seeds", "Ramdev Spice", "Sunrise Spice", "Suhana Spice"};
            return brands;
        }
        // 157. Mustard Seeds
        else if (ProductNames.equals("Mustard Seeds")) {
            String brands[] = {"Catch", "MDH", "Everest", "Ramdev", "Sakthi", "Urban Basket", "Daily Fresh", "Royal Choice", "Aachi", "Eastern", "Tata Sampann", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Urban Platter", "Organic India", "24 Mantra", "Patanjali", "Nilon's", "Vikas", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "MTR", "Eastern Spice", "Aachi Seeds", "Sakthi Seeds", "Ramdev Spice", "Sunrise Spice", "Suhana Spice"};
            return brands;
        }
        // 158. Sesame Seeds
        else if (ProductNames.equals("Sesame Seeds")) {
            String brands[] = {"Catch", "MDH", "Everest", "Ramdev", "Sakthi", "Urban Basket", "Daily Fresh", "Royal Choice", "Aachi", "Eastern", "Tata Sampann", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Urban Platter", "Organic India", "24 Mantra", "Patanjali", "Nilon's", "Vikas", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "MTR", "Eastern Spice", "Aachi Seeds", "Sakthi Seeds", "Ramdev Spice", "Sunrise Spice", "Suhana Spice"};
            return brands;
        }
        // 159. Poppy Seeds
        else if (ProductNames.equals("Poppy Seeds")) {
            String brands[] = {"Catch", "MDH", "Everest", "Ramdev", "Sakthi", "Urban Basket", "Daily Fresh", "Royal Choice", "Aachi", "Eastern", "Tata Sampann", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Urban Platter", "Organic India", "24 Mantra", "Patanjali", "Nilon's", "Vikas", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "MTR", "Eastern Spice", "Aachi Seeds", "Sakthi Seeds", "Ramdev Spice", "Sunrise Spice", "Suhana Spice"};
            return brands;
        }
        // 160. Fennel Seeds
        else if (ProductNames.equals("Fennel Seeds")) {
            String brands[] = {"Catch", "MDH", "Everest", "Ramdev", "Sakthi", "Urban Basket", "Daily Fresh", "Royal Choice", "Aachi", "Eastern", "Tata Sampann", "Pushp", "Goldiee", "Rakesh", "Cookme", "Sunrise", "Suhana", "Priya", "Keya", "Urban Platter", "Organic India", "24 Mantra", "Patanjali", "Nilon's", "Vikas", "Majithia", "Badari", "Parampara", "Swad", "Kitchen King", "MTR", "Eastern Spice", "Aachi Seeds", "Sakthi Seeds", "Ramdev Spice", "Sunrise Spice", "Suhana Spice"};
            return brands;
        }

        // 161. Garbage Bags (Small)
        else if (ProductNames.equals("Small Garbage Bags")) {
            String brands[] = {"Shalimar", "Presto", "Ecopack", "Modi", "Urban Basket", "Daily Fresh", "Royal Choice", "Reliance", "D-Mart", "EasyDay", "BigBasket", "Nature's", "Spencer's", "HyperCity", "Metro", "Star", "Spar", "Easy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya"};
            return brands;
        }
        // 162. Garbage Bags (Large)
        else if (ProductNames.equals("Large Garbage Bags")) {
            String brands[] = {"Shalimar", "Presto", "Ecopack", "Modi", "Urban Basket", "Daily Fresh", "Royal Choice", "Reliance", "D-Mart", "EasyDay", "BigBasket", "Nature's", "Spencer's", "HyperCity", "Metro", "Star", "Spar", "Easy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya"};
            return brands;
        }
        // 163. Dish Soap (Liquid)
        else if (ProductNames.equals("Dish Soap Liquid")) {
            String brands[] = {"Vim", "Pril", "Fairy", "Exo", "Gagan", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Sabena", "Sparkle", "Cleanzo", "Joy", "Dettol", "Savlon", "Lifebuoy", "Godrej", "Harpic", "Lizol", "Colin", "White Phenyl", "Green Phenyl", "Black Phenyl", "Pine Oil", "Lemon Soap", "Floral Soap", "Jasmine Soap", "Rose Soap", "Lavender Soap", "Anti-Bacterial", "Eco-Friendly", "Herbal Soap", "Gaunyle Soap", "Himalaya Soap", "Biotique Soap", "Mamaearth Soap", "WOW Soap"};
            return brands;
        }
        // 164. Laundry Pods
        else if (ProductNames.equals("Laundry Pods")) {
            String brands[] = {"Ariel Matic Pods", "Surf Excel Pods", "Tide Pods", "Urban Basket", "Daily Fresh", "Royal Choice", "Lenor Pods", "Downy Pods", "Snuggle Pods", "Gain Pods", "Bounce Pods", "Purex Pods", "Woolite Pods", "Method Pods", "Seventh Gen Pods", "Mrs Meyer Pods", "Ecover Pods", "Attitude Pods", "Nellie Pods", "Molly Pods", "Charlie Pods", "Grab Green Pods", "Better Life Pods", "Babyganic Pods", "Dreft Pods", "All Pods", "Arm & Hammer Pods", "Persil Pods", "Wisk Pods", "Oxiclean Pods", "Shout Pods", "Resolve Pods", "Oxi Pods", "Clorox Pods", "Lysol Pods", "Pine Pods", "Clean Pods"};
            return brands;
        }
        // 165. Bleach
        else if (ProductNames.equals("Bleach")) {
            String brands[] = {"Clorox", "Robin", "Ala", "Vanish", "Urban Basket", "Daily Fresh", "Royal Choice", "Lysol", "Pine-Sol", "Mr. Clean", "Seventh Gen", "Mrs Meyer", "Ecover", "Attitude", "Nellie", "Molly", "Charlie", "Grab Green", "Better Life", "Babyganic", "Dreft", "All", "Arm & Hammer", "Persil", "Wisk", "Oxiclean", "Shout", "Resolve", "Oxi", "Comfort", "Surf", "Ariel", "Lenor", "Downy", "Snuggle", "Gain", "Bounce"};
            return brands;
        }
        // 166. Glass Polisher
        else if (ProductNames.equals("Glass Polisher")) {
            String brands[] = {"Colin", "Windex", "Mr Muscle", "Harpic", "Lizol", "Urban Basket", "Daily Fresh", "Royal Choice", "Dettol", "Savlon", "Domex", "Kiwi", "Cherry", "Waxpol", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra", "Super", "Nature", "Pure Polisher"};
            return brands;
        }
        // 167. Wood Polisher
        else if (ProductNames.equals("Wood Polisher")) {
            String brands[] = {"Pledge", "Old English", "Kiwi", "Cherry", "Waxpol", "Urban Basket", "Daily Fresh", "Royal Choice", "Colin", "Windex", "Mr Muscle", "Harpic", "Lizol", "Dettol", "Savlon", "Domex", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra", "Super Polisher"};
            return brands;
        }
        // 168. Silver Polisher
        else if (ProductNames.equals("Silver Polisher")) {
            String brands[] = {"Silvo", "Goddard's", "Wright's", "Hagerty", "Urban Basket", "Daily Fresh", "Royal Choice", "Colin", "Windex", "Mr Muscle", "Harpic", "Lizol", "Dettol", "Savlon", "Domex", "Kiwi", "Cherry", "Waxpol", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro Polisher"};
            return brands;
        }
        // 169. Leather Polisher
        else if (ProductNames.equals("Leather Polisher")) {
            String brands[] = {"Kiwi", "Cherry", "Waxpol", "Pledge", "Old English", "Urban Basket", "Daily Fresh", "Royal Choice", "Colin", "Windex", "Mr Muscle", "Harpic", "Lizol", "Dettol", "Savlon", "Domex", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nirma", "Ghadi", "Fena", "Tide", "Ariel", "Surf", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra", "Super Polisher", "Leather Care"};
            return brands;
        }
        // 170. Shoe Polish
        else if (ProductNames.equals("Shoe Polish")) {
            String brands[] = {"Kiwi", "Cherry Blossom", "Waxpol", "Helios", "Urban Basket", "Daily Fresh", "Royal Choice", "Mansion", "Lincoln", "Angelus", "Saphir", "Collonil", "Meltonian", "Kelly's", "Fiebing's", "Dritz", "Tandy", "Hoffmann", "Cadillac", "Bickmore", "Lexol", "Weiman", "Guardsman", "Howard", "Murphys", "Method", "Bona", "Swiffer", "Shark", "Bissell", "Dyson", "Miele", "Hoover", "Eureka", "Kenmore", "Dirt Devil", "Oreck"};
            return brands;
        }

        // 171. Coffee Beans
        else if (ProductNames.equals("Coffee Beans")) {
            String brands[] = {"Nescafe", "Bru", "Davidoff", "Starbucks", "Blue Tokai", "Urban Basket", "Daily Fresh", "Royal Choice", "Sleepy Owl", "Araku", "Third Wave", "Flying Squirrel", "Hatti Kaapi", "Narasu's", "Leo", "Cothas", "Bayar's", "Sunbean", "Tata Coffee", "CCD", "Lavazza", "Illy", "Country Bean", "Rage", "Beanly", "Seven Beans", "KC Roasters", "TGL", "Great Indian", "SLO", "Black Baza", "Halli Berri", "Kaffa", "Ainmane", "Malgudi", "Minerva", "Continental"};
            return brands;
        }
        // 172. Green Tea Bags
        else if (ProductNames.equals("Green Tea Bags")) {
            String brands[] = {"Lipton", "Tetley", "Organic India", "Twinings", "Tata Tea", "Urban Basket", "Daily Fresh", "Royal Choice", "Society", "Wagh Bakri", "Goodricke", "Girnar", "Marvel", "Pataka", "Tulsi", "Lemon", "Masala", "Assam", "Darjeeling", "Nilgiri", "White", "Oolong", "Herbal", "Earl Grey", "Matcha", "Chai Point", "Chaayos", "TGL", "Te-A-Me", "Vahdam", "Teamonk", "The Tea Shelf", "Udyan", "Karma Kettle", "Gaia", " Typhoo", "Eco Valley"};
            return brands;
        }
        // 173. Black Tea
        else if (ProductNames.equals("Black Tea")) {
            String brands[] = {"Tata Tea", "Red Label", "Taj Mahal", "Society", "Wagh Bakri", "Urban Basket", "Daily Fresh", "Royal Choice", "Lipton", "Tetley", "Organic India", "Twinings", "Goodricke", "Girnar", "Marvel", "Pataka", "Tulsi", "Green", "Lemon", "Masala", "Assam", "Darjeeling", "Nilgiri", "White", "Oolong", "Herbal", "Earl Grey", "Matcha", "Chai Point", "Chaayos", "TGL", "Te-A-Me", "Vahdam", "Teamonk", "The Tea Shelf", "Udyan", "Karma Kettle"};
            return brands;
        }
        // 174. Masala Tea
        else if (ProductNames.equals("Masala Tea")) {
            String brands[] = {"Tata Tea", "Red Label", "Taj Mahal", "Society", "Wagh Bakri", "Urban Basket", "Daily Fresh", "Royal Choice", "Lipton", "Tetley", "Organic India", "Twinings", "Goodricke", "Girnar", "Marvel", "Pataka", "Tulsi", "Green", "Lemon", "Masala", "Assam", "Darjeeling", "Nilgiri", "White", "Oolong", "Herbal", "Earl Grey", "Matcha", "Chai Point", "Chaayos", "TGL", "Te-A-Me", "Vahdam", "Teamonk", "The Tea Shelf", "Udyan", "Karma Kettle"};
            return brands;
        }
        // 175. Lemon Tea
        else if (ProductNames.equals("Lemon Tea")) {
            String brands[] = {"Lipton", "Tetley", "Tata Tea", "Nestle", "Urban Basket", "Daily Fresh", "Royal Choice", "Organic India", "Twinings", "Goodricke", "Girnar", "Marvel", "Pataka", "Tulsi", "Green", "Masala", "Assam", "Darjeeling", "Nilgiri", "White", "Oolong", "Herbal", "Earl Grey", "Matcha", "Chai Point", "Chaayos", "TGL", "Te-A-Me", "Vahdam", "Teamonk", "The Tea Shelf", "Udyan", "Karma Kettle", "Gaia", "Typhoo", "Eco Valley", "Society"};
            return brands;
        }
        // 176. Ice Tea (Powder)
        else if (ProductNames.equals("Ice Tea Powder")) {
            String brands[] = {"Lipton", "Nestea", "Tang", "Rasna", "Urban Basket", "Daily Fresh", "Royal Choice", "Tropicana", "Real", "Paper Boat", "B Natural", "Maaza", "Frooti", "Slice", "Minute Maid", "Appy Fizz", "Safal", "Patanjali", "Himalaya", "Organic India", "24 Mantra", "Raw Pressery", "Epigamia", "Coolberg", "Catch", "Rooh Afza", "Mapro", "Mala's", "Guruji", "Hitkary", "Ganesh", "Haldiram's", "Bikano", "Priya", "Society", "Tetley", "Vahdam"};
            return brands;
        }
        // 177. Drinking Chocolate
        else if (ProductNames.equals("Drinking Chocolate")) {
            String brands[] = {"Cadbury", "Hershey's", "Nestle", "Amul", "Milo", "Urban Basket", "Daily Fresh", "Royal Choice", "Horlicks", "Bournvita", "Boost", "Complan", "Protinex", "Patanjali", "Himalaya", "Amway", "Ensure", "Pediasure", "Women's Horlicks", "Junior Horlicks", "Mother's Horlicks", "Lite Horlicks", "Gold Horlicks", "Viva", "Maltova", "Aktavite", "Ovaltine", "Nesquik", "Tang", "Rasna", "Glucon-D", "Enerzal", "Gatorade", "Apollo", "Zandu", "Dabur", "Society"};
            return brands;
        }
        // 178. Condensed Milk
        else if (ProductNames.equals("Condensed Milk")) {
            String brands[] = {"Amul Mithai Mate", "Nestle Milkmaid", "Mother Dairy", "Nandini", "Heritage", "Urban Basket", "Daily Fresh", "Royal Choice", "Milky Mist", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Epigamia", "Anchor", "Lurpak", "President", "Kerrygold"};
            return brands;
        }
        // 179. Fresh Cream
        else if (ProductNames.equals("Fresh Cream")) {
            String brands[] = {"Amul", "Mother Dairy", "Nandini", "Heritage", "Milky Mist", "Urban Basket", "Daily Fresh", "Royal Choice", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Epigamia", "Anchor", "Lurpak", "President", "Kerrygold", "Nestle"};
            return brands;
        }
        // 180. Curd (Cup)
        else if (ProductNames.equals("Cup Curd")) {
            String brands[] = {"Amul", "Mother Dairy", "Nandini", "Heritage", "Milky Mist", "Urban Basket", "Daily Fresh", "Royal Choice", "Aavin", "Gokul", "Parag", "Hatsun", "Patanjali", "Anik", "Mahanand", "Warana", "Dudhsagar", "Verka", "Vita", "Saras", "Sudha", "Milma", "Omfed", "Gwalior", "Nova", "Param", "Gowardhan", "Keventers", "Country Delight", "Akshayakalpa", "Pride of Cows", "Epigamia", "Nestle", "Danone", "Yakult", "Baskin", "Walls"};
            return brands;
        }

        // 181. Dishwash Sponge
        else if (ProductNames.equals("Dishwash Sponge")) {
            String brands[] = {"Scotch-Brite", "Gala", "Exo", "Vim", "Pril", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Gagan", "Sabena", "Sparkle", "Cleanzo", "Joy", "Dettol", "Savlon", "Lifebuoy", "Godrej", "Harpic", "Lizol", "Colin", "Dettol Sponge", "Savlon Sponge", "Domex", "Kiwi", "Cherry", "Waxpol", "Tide", "Ariel", "Surf", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra"};
            return brands;
        }
        // 182. Steel Scrubber
        else if (ProductNames.equals("Steel Scrubber")) {
            String brands[] = {"Scotch-Brite", "Gala", "Exo", "Vim", "Pril", "Urban Basket", "Daily Fresh", "Royal Choice", "Patanjali", "Gagan", "Sabena", "Sparkle", "Cleanzo", "Joy", "Dettol", "Savlon", "Lifebuoy", "Godrej", "Harpic", "Lizol", "Colin", "Dettol Scrubber", "Savlon Scrubber", "Domex", "Kiwi", "Cherry", "Waxpol", "Tide", "Ariel", "Surf", "Wheel", "Rin", "Active", "Smart", "Elite", "Pro", "Ultra"};
            return brands;
        }
        // 183. Floor Mop
        else if (ProductNames.equals("Floor Mop")) {
            String brands[] = {"Gala", "Scotch-Brite", "Presto", "Spotzero", "Milton", "Urban Basket", "Daily Fresh", "Royal Choice", "Casabella", "O-Cedar", "Libman", "Vileda", "Rubbermaid", "Swiffer", "Shark", "Bissell", "Dyson", "Miele", "Hoover", "Eureka", "Kenmore", "Dirt Devil", "Oreck", "Fuller", "Method", "Bona", "Murphy", "Old English", "Pledge", "Kiwi", "Cherry", "Waxpol", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril"};
            return brands;
        }
        // 184. Broom
        else if (ProductNames.equals("Broom")) {
            String brands[] = {"Gala", "Spotzero", "Scotch-Brite", "Milton", "Presto", "Urban Basket", "Daily Fresh", "Royal Choice", "Casabella", "O-Cedar", "Libman", "Vileda", "Rubbermaid", "Swiffer", "Shark", "Bissell", "Dyson", "Miele", "Hoover", "Eureka", "Kenmore", "Dirt Devil", "Oreck", "Fuller", "Method", "Bona", "Murphy", "Old English", "Pledge", "Kiwi", "Cherry", "Waxpol", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril"};
            return brands;
        }
        // 185. Dustpan
        else if (ProductNames.equals("Dustpan")) {
            String brands[] = {"Gala", "Spotzero", "Scotch-Brite", "Milton", "Presto", "Urban Basket", "Daily Fresh", "Royal Choice", "Casabella", "O-Cedar", "Libman", "Vileda", "Rubbermaid", "Swiffer", "Shark", "Bissell", "Dyson", "Miele", "Hoover", "Eureka", "Kenmore", "Dirt Devil", "Oreck", "Fuller", "Method", "Bona", "Murphy", "Old English", "Pledge", "Kiwi", "Cherry", "Waxpol", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril"};
            return brands;
        }
        // 186. Cleaning Wipes
        else if (ProductNames.equals("Cleaning Wipes")) {
            String brands[] = {"Dettol", "Savlon", "Lizol", "Colin", "Harpic", "Urban Basket", "Daily Fresh", "Royal Choice", "Domex", "Scotch-Brite", "Gala", "Presto", "Spotzero", "Milton", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep", "Swad", "Chaitanya", "Ganesh", "Gowardhan", "Keya", "Vim", "Pril", "Exo", "Odopic"};
            return brands;
        }
        // 187. Napkins (Paper)
        else if (ProductNames.equals("Paper Napkins")) {
            String brands[] = {"Paseo", "Selpak", "Origami", "Dignity", "Urban Basket", "Daily Fresh", "Royal Choice", "Scott", "Kleenex", "Soft Touch", "Vinda", "Dettol", "Kimberly Clark", "BigBazaar", "Reliance", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep"};
            return brands;
        }
        // 188. Face Tissues
        else if (ProductNames.equals("Face Tissues")) {
            String brands[] = {"Paseo", "Selpak", "Origami", "Dignity", "Urban Basket", "Daily Fresh", "Royal Choice", "Scott", "Kleenex", "Soft Touch", "Vinda", "Dettol", "Kimberly Clark", "BigBazaar", "Reliance", "D-Mart", "Star Bazaar", "EasyDay", "Nilgiris", "Heritage", "Nandini", "Amul", "Mother Dairy", "Urban Platter", "Organic Tattva", "24 Mantra", "True Elements", "Manna", "Pro Nature", "Safe Harvest", "Natureland", "Agrofresh", "Farmley", "GoodDiet", "HappyLo", "Laxmi", "Deep"};
            return brands;
        }
        // 189. Wet Wipes (Face)
        else if (ProductNames.equals("Face Wet Wipes")) {
            String brands[] = {"Himalaya", "Johnson's", "Kara", "Nivea", "Dove", "Urban Basket", "Daily Fresh", "Royal Choice", "Mamaearth", "WOW", "Biotique", "Khadi", "Joy", "VLCC", "Lotus", "Garnier", "Lakme", "Pond's", "Everyuth", "Aroma Magic", "Good Vibes", "Plum", "WishCare", "Minimalist", "The Derma Co", "Dot & Key", "mCaffeine", "Simple", "Cetaphil", "Sebamed", "Aveeno", "Jergens", "Lubriderm", "Eucerin", "St. Ives", "Palmer's", "Neutrogena"};
            return brands;
        }
        // 190. Hand Sanitizer (Gel)
        else if (ProductNames.equals("Hand Sanitizer Gel")) {
            String brands[] = {"Dettol", "Lifebuoy", "Savlon", "Himalaya", "SterloMax", "Urban Basket", "Daily Fresh", "Royal Choice", "Godrej Protekt", "Dabur", "Patanjali", "Bacto-V", "Saniter", "Pax", "Gully", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril", "Exo", "Odopic", "Nivea", "Dove", "Lux", "Santoor", "Cinthol", "Hamam", "Margo", "Fiama", "Vivel", "Rexona", "Liril", "Khadi", "Biotique", "Mamaearth", "WOW"};
            return brands;
        }

        // 191. Notebook
        else if (ProductNames.equals("Notebook")) {
            String brands[] = {"Classmate", "Navneet", "ITC", "Luxor", "Urban Basket", "Daily Fresh", "Royal Choice", "Reynolds", "Cello", "Parker", "Pilot", "Apsara", "Camlin", "Faber-Castell", "Staedtler", "Nataraj", "Bic", "Papermate", "Sharpie", "Uni-ball", "Pentel", "Zebra", "Cross", "Montblanc", "Sheaffer", "Moleskine", "Rhodia", "Leuchtturm", "Clairefontaine", "Fabriano", "Strathmore", "Canson", "Winsor & Newton", "Daler Rowney", "Liquitex", "Pebeo", "Golden"};
            return brands;
        }
        // 192. Sticky Notes
        else if (ProductNames.equals("Sticky Notes")) {
            String brands[] = {"3M Post-it", "Luxor", "Navneet", "Classmate", "Urban Basket", "Daily Fresh", "Royal Choice", "Reynolds", "Cello", "Parker", "Pilot", "Apsara", "Camlin", "Faber-Castell", "Staedtler", "Nataraj", "Bic", "Papermate", "Sharpie", "Uni-ball", "Pentel", "Zebra", "Cross", "Montblanc", "Sheaffer", "Moleskine", "Rhodia", "Leuchtturm", "Clairefontaine", "Fabriano", "Strathmore", "Canson", "Winsor & Newton", "Daler Rowney", "Liquitex", "Pebeo", "Golden"};
            return brands;
        }
        // 193. Glue Stick
        else if (ProductNames.equals("Glue Stick")) {
            String brands[] = {"Fevistik", "Camel", "Faber-Castell", "Luxor", "Urban Basket", "Daily Fresh", "Royal Choice", "Navneet", "Classmate", "Reynolds", "Cello", "Parker", "Pilot", "Apsara", "Staedtler", "Nataraj", "Bic", "Papermate", "Sharpie", "Uni-ball", "Pentel", "Zebra", "Cross", "Montblanc", "Sheaffer", "Moleskine", "Rhodia", "Leuchtturm", "Clairefontaine", "Fabriano", "Strathmore", "Canson", "Winsor & Newton", "Daler Rowney", "Liquitex", "Pebeo", "Golden"};
            return brands;
        }
        // 194. Scissors
        else if (ProductNames.equals("Scissors")) {
            String brands[] = {"Fiskars", "Luxor", "Faber-Castell", "Kangaro", "Urban Basket", "Daily Fresh", "Royal Choice", "Navneet", "Classmate", "Reynolds", "Cello", "Parker", "Pilot", "Apsara", "Camlin", "Staedtler", "Nataraj", "Bic", "Papermate", "Sharpie", "Uni-ball", "Pentel", "Zebra", "Cross", "Montblanc", "Sheaffer", "Moleskine", "Rhodia", "Leuchtturm", "Clairefontaine", "Fabriano", "Strathmore", "Canson", "Winsor & Newton", "Daler Rowney", "Liquitex", "Pebeo"};
            return brands;
        }
        // 195. Ruler
        else if (ProductNames.equals("Ruler")) {
            String brands[] = {"Nataraj", "Apsara", "Camlin", "Faber-Castell", "Urban Basket", "Daily Fresh", "Royal Choice", "Luxor", "Navneet", "Classmate", "Reynolds", "Cello", "Parker", "Pilot", "Staedtler", "Bic", "Papermate", "Sharpie", "Uni-ball", "Pentel", "Zebra", "Cross", "Montblanc", "Sheaffer", "Moleskine", "Rhodia", "Leuchtturm", "Clairefontaine", "Fabriano", "Strathmore", "Canson", "Winsor & Newton", "Daler Rowney", "Liquitex", "Pebeo", "Golden", "T-Square"};
            return brands;
        }
        // 196. Eraser
        else if (ProductNames.equals("Eraser")) {
            String brands[] = {"Apsara", "Nataraj", "Camlin", "Faber-Castell", "Urban Basket", "Daily Fresh", "Royal Choice", "Staedtler", "Luxor", "Navneet", "Classmate", "Reynolds", "Cello", "Parker", "Pilot", "Bic", "Papermate", "Sharpie", "Uni-ball", "Pentel", "Zebra", "Cross", "Montblanc", "Sheaffer", "Moleskine", "Rhodia", "Leuchtturm", "Clairefontaine", "Fabriano", "Strathmore", "Canson", "Winsor & Newton", "Daler Rowney", "Liquitex", "Pebeo", "Golden", "Pentel Hi-Polymer"};
            return brands;
        }
        // 197. Sharpener
        else if (ProductNames.equals("Sharpener")) {
            String brands[] = {"Nataraj", "Apsara", "Camlin", "Faber-Castell", "Urban Basket", "Daily Fresh", "Royal Choice", "Staedtler", "Luxor", "Navneet", "Classmate", "Reynolds", "Cello", "Parker", "Pilot", "Bic", "Papermate", "Sharpie", "Uni-ball", "Pentel", "Zebra", "Cross", "Montblanc", "Sheaffer", "Moleskine", "Rhodia", "Leuchtturm", "Clairefontaine", "Fabriano", "Strathmore", "Canson", "Winsor & Newton", "Daler Rowney", "Liquitex", "Pebeo", "Golden", "KUM"};
            return brands;
        }
        // 198. Calculator
        else if (ProductNames.equals("Calculator")) {
            String brands[] = {"Casio", "Texas Instruments", "Citizen", "Sharp", "Urban Basket", "Daily Fresh", "Royal Choice", "HP", "Canon", "Orpat", "Ajanta", "Patanjali", "Himalaya", "Biotique", "Khadi", "Mamaearth", "WOW", "Joy", "Ayush", "Vicco", "Dabur", "Meswak", "Babool", "Vantej", "Glister", "Amway", "Vestige", "Modicare", "Forever", "Herbalife", "Oriflame", "Avon", "Tupperware", "Philips", "Panasonic", "Sony", "Dell"};
            return brands;
        }
        // 199. Desk Lamp
        else if (ProductNames.equals("Desk Lamp")) {
            String brands[] = {"Philips", "Havells", "Syska", "Bajaj", "Urban Basket", "Daily Fresh", "Royal Choice", "Usha", "Orient", "Crompton", "Polycab", "Wipro", "Anchor", "Luminous", "Microtek", "Exide", "Amaron", "V-Guard", "Livguard", "Okaya", "Su-Kam", "Genus", "Hbl", "Base", "Southern", "Power", "Standard", "Finolex", "Kevaline", "Rock", "Sun Lamp", "Moon Lamp", "IKEA", "Amazon", "Croma", "Reliance", "Tata"};
            return brands;
        }
        // 200. Waste Basket
        else if (ProductNames.equals("Waste Basket")) {
            String brands[] = {"Gala", "Spotzero", "Scotch-Brite", "Milton", "Presto", "Urban Basket", "Daily Fresh", "Royal Choice", "Casabella", "O-Cedar", "Libman", "Vileda", "Rubbermaid", "Swiffer", "Shark", "Bissell", "Dyson", "Miele", "Hoover", "Eureka", "Kenmore", "Dirt Devil", "Oreck", "Fuller", "Method", "Bona", "Murphy", "Old English", "Pledge", "Kiwi", "Cherry", "Waxpol", "Cleanzo", "Sparkle", "Fairy", "Vim", "Pril"};
            return brands;
        }

        return new String[0];
    }
}