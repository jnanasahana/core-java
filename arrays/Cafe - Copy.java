class Cafe
{
public static void main(String[] cafe)
{ 
String cafeName = "Sri Cafe";

String teaNames[] = {"Amrut chaha", "Lemon chaha", " Masala chaha", "Ginger chaha", "Elachi chaha", "Normal chaha", "Black chaha", "Green chaha"};
String coffeeNames[] = {"Normal coffee", "Turkish coffee", "Espresso", "Latte", "Cold coffee", "Irish coffee","Mocha", "Americano", "Cappuccino", "Macchiato", "Flat White", "Cortado", "Long Black", "Ristretto", "Affogato", "Frappe" };
String snackNames[] = {"Kachori", "samosa", "veg roll", "panner roll", "mashroom roll", "dry gobi", "onion pakoda", "veg maggi", "Egg maggi", "Tikki chaat", "Mongalore Bajji", "Mirchi Bajji", "Aloo Tikki", "Cheese Balls", "French Fries", "Fruit Chaat"};

System.out.println("The cafe name is: "+ cafeName);
/*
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
System.out.println("\n List Different SnackNames: \n" + snackNames[0]+"\n"+ snackNames[1]+"\n"+ snackNames[2]+"\n"+ snackNames[3]+"\n"+ snackNames[4]+"\n"+ snackNames[5]+"\n"+ snackNames[6]+"\n"+ snackNames[7]+"\n"+ snackNames[8]+"\n"+ snackNames[9]+"\n"+ snackNames[10]+"\n"+ snackNames[11]+"\n"+ snackNames[12]+"\n"+ snackNames[13]+"\n"+ snackNames[14]+"\n"+ snackNames[15]);*/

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
}
	
} 
}