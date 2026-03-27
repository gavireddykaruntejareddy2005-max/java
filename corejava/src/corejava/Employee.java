package corejava;

public class Employee {
	

	public static void main(String[] args) {
		double pf,gst,da;
		
		String employeeName="KARUN TEJ";
		int employeeID=89;
		int Salary=900000;
		
		pf=Salary*0.03;
		gst=Salary*0.07;
		da=Salary*0.05;
		
		double msal =Salary+da+gst+pf;
		
		System.out.println("****Employee Info*****");
		System.out.println("employeeName="+employeeName);
		System.out.println("Salary="+Salary);
		System.out.println("pf="+pf);
		System.out.println("da ="+da);
		System.out.println("gst="+gst);
		System.out.println("monthly Salary="+msal);
		System.out.println("anuall Salary="+msal*12);
		
		
				
	}

}
