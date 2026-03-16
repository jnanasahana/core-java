class Lays
{ 
public static void main(String[] args)
{
String LaysName = "Barbecue";

/*String ingredients[] = {"Potatoes", "Vegetable oil", "Corn Starch",
 "Caramel color", "Yeast Extract", "Paprika Extract", 
"Garlic Powder", "Mustard Seed Oil"};

System.out.println("Barbecue Ingredients List: \n"+ ingredients[0]+"\n"+ ingredients[1]+"\n"+ ingredients[2]+"\n"+ ingredients[3]+"\n"+ ingredients[4]+"\n"+ ingredients[5]+"\n"+ ingredients[6]+"\n"+ ingredients[7]);*/

System.out.println("Barbecue Ingredients List: ");

String potatoes = "Potatoes";
String vegtableoil = "Vegetable Oil";
String cornstrach = "Corn Starch";
String caramelcolor = "Caramel color";
String yeastExtract = "Yeast Extract";
String paprikeExtract = "Paprika Extract";
String garlicpowder = "Garlic Powder";
String mustardseedoil = "Mustard Seed Oil";

String ingredients[] = {potatoes, vegtableoil, cornstrach, caramelcolor, yeastExtract, paprikeExtract, garlicpowder, mustardseedoil};

for(String ingredient: ingredients){
	System.out.println(ingredient);
	}

}
}
