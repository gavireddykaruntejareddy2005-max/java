package corejava;

public class cricketer {
	String cricketername ;
	int age;
	int jerseynumber;
	static String countryname="INDIA";
	
	public static void main(String[] args) {
		cricketer c1=new cricketer ();
		c1.cricketername="Virat";
		c1.age=36;
		c1.jerseynumber=18;
		System.out.println(c1.cricketername);
		System.out.println(c1.age);
		System.out.println(c1.jerseynumber);
		System.out.println(countryname);
		
		cricketer c2=new cricketer ();
		c2.cricketername="Dhoni";
		c2.age=42;
		c2.jerseynumber=07;
		System.out.println(c2.cricketername);
		System.out.println(c2.age);
		System.out.println(c2.jerseynumber);
		System.out.println(countryname);
		
		cricketer c3=new cricketer ();
		c3.cricketername="Rohit";
		c3.age=37;
		c3.jerseynumber=45;
		System.out.println(c3.cricketername);
		System.out.println(c3.age);
		System.out.println(c3.jerseynumber);
		System.out.println(countryname);

		

				
	}

}
