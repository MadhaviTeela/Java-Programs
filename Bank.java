import java.util.*;
class Account
{
	Scanner sc=new Scanner(System.in);
	long AcNo;
	static int balance;
	//function to print the word format
	void word()
	{
		int bal=this.balance,c=0,r,i;
		int b=this.balance;
		System.out.println("Account Number:"+this.AcNo);
		System.out.print("Remaing Balance:"+this.balance);
		while(bal!=0)
		{
			r=bal%10;
			c++;
			bal=bal/10;
		}
		int[] arr=new int[c];
		for(i=c-1;i>=0;i--)
		{
			arr[i]=b%10;
			b=b/10;
		}
		System.out.print("( ");
		for(i=0;i<c;i++)
		{
			switch(arr[i])
			{
				case 1:
				    System.out.print("ONE ");
					break;
				case 2:
					System.out.print("TWO ");
					break;
				case 3:
					System.out.print("THREE ");
					break;
				case 4:
					System.out.print("FOUR ");
					break;
				case 5:
					System.out.print("FIVE ");
					break;
				case 6:
					System.out.print("SIX ");
					break;
				case 7:
					System.out.print("SEVEN ");
					break;
				case 8:
					System.out.print("EIGHT ");
					break;
				case 9:
					System.out.print("NINE ");
					break;
				case 0:
					System.out.print("ZERO ");
					break;
			}
		}
		System.out.println(" )\n");
	}
    //function to transfer money
	void transfer()
	{
		long an;
		int m;
	        System.out.println("\n***MONEY TRANSFER***");
		System.out.print("Enter the Account number to transer money(11-digit):");
		an=sc.nextLong();
		System.out.print("Enter the amount to transfer:");
		m=sc.nextInt();
		if(this.balance>m)
		{
			this.balance-=m;
			System.out.println("Money is Transferred succesfully from "+this.AcNo+" to "+an);
			this.word();
		}
		else
		    System.out.println("NO ENOUGH BALANCE");
		
	
	}
	//function to withdraw money
	void withdraw()
	{
		System.out.println("***WITHDRAWL***");
		int am;
		System.out.print("Enter the amount to withdraw:");
		am=sc.nextInt();
		if(this.balance>=am)
		{
			this.balance-=am;
			System.out.println("Withdraw is successful");
			this.word();
		}
		else
			System.out.println("NO ENOUGH BALANCE");
	}
	void phonepe()
    {
		System.out.println("***PHONEPE***");
		long mb;
		int am;
		System.out.print("Enter the mobile number to send money:");
		mb=sc.nextLong();
		System.out.print("Enter the amount to send:");
		am=sc.nextInt();
		if(this.balance>=am)
		{
			this.balance-=am;
			System.out.println("Transaction is successful");
			this.word();
		}
		else
			System.out.println("NO ENOUGH BALANCE");
	}
}
class Bank
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		Account ac=new Account();
		int valid=0,op=0;
		System.out.print("Enter the Account number(11-digit):");
		ac.AcNo=sc.nextLong();
		System.out.print("Enter the Balance:");
		ac.balance=sc.nextInt();
		System.out.println("\nChoose the action");
	        System.out.println("1.Transfer Money\n2.Withdraw\n3.PhonePe\n4.Exit");
		System.out.print("Enter the option:");
		op=sc.nextInt();
        while(op!=4)
		{
			switch(op)
			{
				case 1:
					ac.transfer();
					break;
				case 2:
					ac.withdraw();
					break;
				case 3:
					ac.phonepe();
					break;
				default:
					System.out.println("Invalid option");
					break;
			}
            System.out.println("\nChoose the action");
			System.out.println("1.Transfer Money\n2.Withdraw\n3.PhonePe\n4.Exit");
			System.out.print("Enter the option:");
			op=sc.nextInt();
			
	    }
	}
	
}