class WorldCup
{
public static void main(String[] arg)
{
String WorldCup = "ICC Men's T20 WorldCup 2026";

	/*String GroupA[] = {"India", "USA", "Pakistan", "Namibia", "Netherlands"};
    String GroupB[] = {"Sri Lanka", "Australia", "Ireland", "Oman", "Zimbabwe"};
    String GroupC[] = {"England", "West Indies", "Bangladesh", "Nepal", "Italy"};
	String GroupD[] = {"New Zealand", "South Africa", "Afghanistan", "UAE", "Canada"};*/

System.out.println("The World Cup: " + WorldCup);

String ind = "India";
String usa = "USA";
String pak = "Pakistan";
String nam = "Namibia";
String net = "Netherlands";

String GroupA[] = {ind, usa, pak, nam, net};

String sri = "Sri Lanka";
String ast = "Australia";
String ire = "Ireland";
String om = "Oman";
String zim = "Zimbabwe";

String GroupB[] = {sri, ast, ire, om, zim};

String eng = "England";
String wti = "West Indies";
String ban = "Bangladesh";
String nep = "Nepal";
String ity = "Italy";

String GroupC[] = {eng,wti, ban, nep, ity};

String nwz = "New Zealand";
String sa = "South Africa";
String afg = "Afghanistan";
String uae = "UAE";
String cda = "canada";

String GroupD[] = {nwz, sa, afg, uae, cda};

/*System.out.println("The GroupA List:\n" + GroupA[0]+"\n"+ GroupA[1]+"\n"+ GroupA[2]+"\n"+ GroupA[3]+"\n"+ GroupA[4]);
System.out.println("The GroupB List:\n" + GroupB[0]+"\n"+ GroupB[1]+"\n"+ GroupB[2]+"\n"+ GroupB[3]+"\n"+ GroupB[4]);
System.out.println("The GroupC List:\n" + GroupC[0]+"\n"+ GroupC[1]+"\n"+ GroupC[2]+"\n"+ GroupC[3]+"\n"+ GroupC[4]);
System.out.println("The GroupD List:\n" + GroupD[0]+"\n"+ GroupD[1]+"\n"+ GroupD[2]+"\n"+ GroupD[3]+"\n"+ GroupD[4]);*/

		System.out.println("\nGroup A Teams:");
        for (String team : GroupA) {
            System.out.println(team);
        }

        System.out.println("\nGroup B Teams:");
        for (String team : GroupB) {
            System.out.println(team);
        }

        System.out.println("\nGroup C Teams:");
        for (String team : GroupC) {
            System.out.println(team);
        }

        System.out.println("\nGroup D Teams:");
        for (String team : GroupD) {
            System.out.println(team);
        }
}
}