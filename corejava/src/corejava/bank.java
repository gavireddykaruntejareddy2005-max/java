package corejava;

public class bank {
	int accountNumber;
	String accountHolderName;
	int balance;
	static String branch="KADAPA";
	static String bankname="ICICI";
	
	public static void main(String[] args) {
		bank b =new bank ();
		b.accountHolderName="Karun";
		b.accountNumber=10101;
		b.balance=5000;
		System.out.println(b.accountHolderName);
		System.out.println(b.accountNumber);
		System.out.println(b.balance);
		System.out.println(branch);
		System.out.println(bankname);
		
		bank b1=new bank();
		b1.accountHolderName="Kalyani";
		b1.accountNumber=265469995;
		b1.balance=50000;
		System.out.println(b1.accountHolderName);
		System.out.println(b1.accountNumber);
		System.out.println(b1.balance);
		System.out.println(branch);
		System.out.println(bankname);
				
		bank b2=new bank();
		b2.accountHolderName="Charitha ";
		b2.accountNumber=54548455;
		b2.balance=500000;
		System.out.println(b2.accountHolderName);
		System.out.println(b2.accountNumber);
		System.out.println(b2.balance);
		System.out.println(branch);
		System.out.println(bankname);
		
		
		
		
		
	  
	

	}

}
