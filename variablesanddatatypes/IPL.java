class IPL
{
public static void main(String[] args)
{
String IPL = "Indian Premier League 2025";

String rcb = "RCB";
String pbks = "PBKS";
String gt = "GT";
String mi = "MI";
String dc = "DC";
String srh = "SRH";
String lsg = "LSG";
String kkr = "KKR";
String rr = "RR";
String csk = "CSK";

/*String TeamNames[] = {"RCB", "PBKS", 
					"GT", "MI",
					"DC", "SRH", 
					"LSG", "KKR", 
					"RR", "CSK"};

System.out.println("The IPL Men's:\n" + IPL);

System.out.println("The List of IPL Men's 2025:\n" 
					+TeamNames[0]
					+"\n"+ TeamNames[1]
					+"\n"+ TeamNames[2]
					+"\n"+ TeamNames[3]
					+"\n"+ TeamNames[4]
					+"\n"+ TeamNames[5]
					+"\n"+ TeamNames[6]
					+"\n"+ TeamNames[7]
					+"\n"+ TeamNames[8]
					+"\n"+ TeamNames[9]);*/
					
System.out.println("The IPL Men's:\n" + IPL);
String TeamNames[] = {rcb, pbks, gt, mi, dc, srh, lsg, kkr, rr, csk};
					
/*for(String TeamName: TeamNames){
	System.out.println(TeamName);
}*/

for(int index = 0; index < TeamNames.length; index++){
	System.out.println(TeamNames[index]);
}

}
}