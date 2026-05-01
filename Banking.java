import java.lang.*;
import java.util.Scanner;
class Operations
{
   static Scanner sn = new Scanner(System.in);
   static void display(int cash)
   {
     Banking.b = Banking.b - cash;
     System.out.println("Account number: "+Banking.ac);
     System.out.println("Your available balance : "+Banking.b);
     System.out.println("_________Thank you! Visit again!___________");
   }
   static void withdrawal()
   {
       System.out.print("Enter money to be withdrawed:");
       int w = sn.nextInt();
       System.out.println("_______withdrawed successful_______");
       display(w);
   }
   static void Transfer()
   {
       System.out.print("Enter account number to trasfer:");
       long act = sn.nextLong();
       System.out.print("Enter money to be trasfer:");
       int m = sn.nextInt();
       System.out.println("_______Transfered successful_______");
       display(m);
    }
    static void phonepay()
    {
       System.out.print("Enter phone number to trasfer:");
       long ph = sn.nextLong();
       System.out.print("Enter money to be trasfer:");
       int mon = sn.nextInt();
       System.out.println("________phonepay successful________");
       display(mon);
    }
}
class Banking
{
  static long ac;
  static int b;
  public static void main(String args[])
  {
      Scanner s = new Scanner(System.in);
      System.out.print("Enter your Bank account number:");
      ac = s.nextLong();
      System.out.print("Enter your Bank Balance:");
      b = s.nextInt();
      System.out.println("Choose from the below:\n1.Withdrawal\n2.Transfer money to another's account\n3.Phonepay\n4.exit()");
      while(true)
      {
      System.out.print("Enter your option:");
      byte op = s.nextByte();
      switch(op)
      {
          case 1:
             Operations.withdrawal();
             break;
          case 2:
             Operations.Transfer();
             break;
          case 3:
             Operations.phonepay();
             break;
          case 4:
             System.exit(0);
          default:
             System.out.println("Invalid operator");     
             break;  
      }
      }
  }
}