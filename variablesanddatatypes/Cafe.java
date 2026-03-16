class Cafe
{
public static void main(String[] cafe)
{ 
String cafeName = "Sri Cafe";

System.out.println("\n Tea Names:\n");
String amurtchaha = "Amurt chaha";
String lemonchaha = "Lemon chaha";
String masalachaha = "Masala chaha";
String gingerchaha = "Ginger chaha";
String elachichaha = "Elachi chaha";
String normalchaha = "Normal chaha";
String blackchaha = "Black chaha";
String greenchaha = "Green chaha";

String teaNames[] = {amurtchaha, lemonchaha, masalachaha, gingerchaha, elachichaha, normalchaha, blackchaha, greenchaha};
getTeaNames(teaNames);
/*for(String teaName : teaNames){
			System.out.println(teaName);
}*/

System.out.println("\n Coffee Names: \n");
String normalcoffee = "Normal coffee";
String turkishcoffee = "Turkish coffee";
String espresso = "Espresso";
String latte = "Latte";
String coldcoffee = "Cold Coffee";
String irishcoffee = "Irish Coffee";
String mocha = "Mocha";
String americano = "Americano";
String cappuccino = "Cappuccino";
String macchiato = "Macchiato";
String flatwhite = "Flat White";
String cortado = "Cortado";
String longblack = "Long Black";
String ristretto = "Ristretto";
String affogato = "Affogato";
String frappe = "Frappe";

String coffeeNames[] = {normalcoffee, turkishcoffee, espresso, latte, coldcoffee, irishcoffee, mocha, americano, cappuccino, macchiato, flatwhite, cortado, longblack, ristretto, affogato, frappe};
getCoffeeNames(coffeeNames);
/*for(String coffeeName : coffeeNames){
			System.out.println(coffeeName);
}*/
		
System.out.println("\n Snack Names: \n");
String kachori = "Kachori";
String samosa = "Samosa";
String vegroll = "Veg roll";
String pannerroll = "panner roll";
String mashroomroll = "mashroom roll";
String drygobi = "drygobi";
String onionpakoda = "onion pakoda";
String vegmaggi = "veg maggi";
String eggmaggi = "egg maggi";
String tikkichaat = "tikki chaat";
String mongalorebajji = "mongalore bajji";
String mirchibajji = " mirchi bajji";
String alootikki = "aloo tikki";
String cheeseballs = "cheese balls";
String frenchfries = "french fries";

String snackNames[] = {kachori, samosa, vegroll, pannerroll, mashroomroll, drygobi, onionpakoda, vegmaggi, eggmaggi, tikkichaat, mongalorebajji, mirchibajji, alootikki, cheeseballs, frenchfries};
getSnackNames(snackNames);
/*for(String SnackName : SnackNames){
			System.out.println(SnackName);
}*/

/*String teaNames[] = {"Amrut chaha", "Lemon chaha", " Masala chaha", "Ginger chaha", "Elachi chaha", "Normal chaha", "Black chaha", "Green chaha"};
String coffeeNames[] = {"Normal coffee", "Turkish coffee", "Espresso", "Latte", "Cold coffee", "Irish coffee","Mocha", "Americano", "Cappuccino", "Macchiato", "Flat White", "Cortado", "Long Black", "Ristretto", "Affogato", "Frappe" };
String snackNames[] = {"Kachori", "samosa", "veg roll", "panner roll", "mashroom roll", "dry gobi", "onion pakoda", "veg maggi", "Egg maggi", "Tikki chaat", "Mongalore Bajji", "Mirchi Bajji", "Aloo Tikki", "Cheese Balls", "French Fries", "Fruit Chaat"};

System.out.println("The cafe name is: "+ cafeName);

String Amrut = teaNames[0];
System.out.println(Amrut);

int noOFTeaNames = teaNames.length;
System.out.println("\nNo of tea added are:" + noOFTeaNames);
System.out.println("\n List Different Tea Names: \n"+ teaNames[0]+"\n"+ teaNames[1]+"\n"+ teaNames[2]+"\n"+ teaNames[3]+"\n"+ teaNames[4]+"\n"+ teaNames[5]+"\n"+ teaNames[6]+"\n"+ teaNames[7]);
int noOFCoffeeNames = coffeeNames.length;
System.out.println("\nNo of coffee added are:" + noOFCoffeeNames);
System.out.println("\n List Different CoffeeNames: \n"+ coffeeNames[0]+"\n"+ coffeeNames[1]+"\n"+ coffeeNames[2]+"\n"+ coffeeNames[3]+"\n"+ coffeeNames[4]+"\n"+ coffeeNames[5]+"\n"+ coffeeNames[6]+"\n"+ coffeeNames[7]+"\n"+ coffeeNames[8]+"\n"+ coffeeNames[9]+"\n"+ coffeeNames[10]+"\n"+ coffeeNames[11]+"\n"+ coffeeNames[12]+"\n"+ coffeeNames[13]+"\n"+ coffeeNames[14]+"\n"+ coffeeNames[15]);
int noOFSnackNames = snackNames.length;
System.out.println("\nNo of Snack added are:" + noOFSnackNames);
System.out.println("\n List Different SnackNames: \n" + snackNames[0]+"\n"+ snackNames[1]+"\n"+ snackNames[2]+"\n"+ snackNames[3]+"\n"+ snackNames[4]+"\n"+ snackNames[5]+"\n"+ snackNames[6]+"\n"+ snackNames[7]+"\n"+ snackNames[8]+"\n"+ snackNames[9]+"\n"+ snackNames[10]+"\n"+ snackNames[11]+"\n"+ snackNames[12]+"\n"+ snackNames[13]+"\n"+ snackNames[14]+"\n"+ snackNames[15]);

//looping statements
//for each
System.out.println("\nNo of tea added are:" );
for(String teaName :teaNames){
	System.out.println(teaName);
}

System.out.println("\nNo of coffee added are:" );
for(String coffeeName: coffeeNames){
	System.out.println(coffeeName);
}

System.out.println("\nNo of Snack added are:");
for(String snackName : snackNames){
	System.out.println(snackName);
}*/
} 

//purpose/ Behavoiur / funationalities
//<access-specifier> returntype methodName(){}
	static void getTeaNames(String teaNames[]) {
        for (String teaName : teaNames) {
            System.out.println(teaName);
        }
    }
	
	static void getCoffeeNames(String coffeeNames[]){
		for(String coffeeName : coffeeNames){
			System.out.println(coffeeName);
		}
	}
	
	static void getSnackNames(String snackNames[]){
		for(String snackName : snackNames){
			System.out.println(snackName);
		}
	}
}
