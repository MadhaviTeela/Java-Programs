import java.lang.*;
import java.util.Scanner;
class Logic
{
    static int power(int a,int b)
    {
      int p = 1;
      for(int i = 0 ;i<b;i++)
      {
         p = p*a;
      }
      return p;
    }
    static void Even(int num)
    {
      if(num%2 == 0)
      {
        System.out.println(num+"is an even number");
      }
      else
      {
        System.out.println(num+"is an odd number");
      }
    }

    static int digits(int num)
    {
      int c = 0,d;
      while(num!=0)
      {
        d = num%10;
        c++;
        num = num/10;
      }
      return c;
    }
    
    static int Evens(int num)
    {
      int c = 0,d;
      while(num!=0)
      {
        d = num%10;
        if(d%2 == 0)
        {
         c++;
        }
        num = num/10;
      }
      return c;
    }
     
    
    static int sum(int num)
    {
      int s = 0,d;
      while(num!=0)
      {
        d = num%10;
        s = s+d;
        num = num/10;
      }
      return s;
    }

    static int reverse(int num)
    {
      int r = 0,d;
      while(num!=0)
      {
        d = num%10;
        r = r*10 + d;
        num = num/10;
      }
      return r;
    }

    
    static void palindrome(int num)
    {
      int temp = num,res;
      res = reverse(num);
      if(res == temp)
          System.out.println(temp+"is palindrome");
      else
          System.out.println(temp+"is not palindrome");
    }
    
    static int armstrong(int num)
    {
       int d,temp = num,s = 0;
       int count = digits(num);
       while(temp!=0)
       {
          d = temp%10;
          s = s+power(d,count);
          temp = temp/10;
       }
       if(s  == num)
           return 1;
           //System.out.println(temp1+"is a armstrong");
       else
           return 0;
           //System.out.println(temp1+"is not a armstrong");
            
    }
    
    static void armstrongs(int num)
    {
      for(int i = 0;i<=num;i++)
      {
         int p = armstrong(i);
         if(p==1)
            System.out.println(i);
      }
    }
    
    static void fib(int num)
    {
      int a = 0,b = 1,c;
      while(a<=num)
      {
        System.out.println(a);
        c = a+b;
        a = b;
        b = c;
      }
    }
   
}

class MenuD
{
   public static void main(String args[])
   {
   Scanner s = new Scanner(System.in);
   System.out.print("Enter a number:");
   int n = s.nextInt();
   System.out.println("Choose the operation from below:");
   System.out.println("1.Even or not\n2.Number of digits\n3.Number of Even numbers\n4.Sum of digits\n5.Reverse of given number\n6.Palindrome or not\n7.Armstrong or not\n8.Armstrong numbers\n9.Fibonacci\n10.Exit");
   while(true)
   {
   System.out.print("Enter your option:");
   int op = s.nextInt();
   int a;
   switch(op)
   {
      case 1:
         Logic.Even(n);
         break; 
      case 2:
         System.out.println("The no.of digits:"+Logic.digits(n));
         break;
      case 3:
         System.out.println("The no.of even numbers:"+Logic.Evens(n));
         break;
      case 4:
         System.out.println("The sum of digits:"+Logic.sum(n));
         break;
      case 5:
         System.out.println("The reverse of given number:"+Logic.reverse(n));
         break;
      case 6:
         Logic.palindrome(n);
         break;
      case 7:
         a=Logic.armstrong(n);
         if(a == 1)
            System.out.println(n+"is a armstrong");
         else
            System.out.println(n+"is not a armstrong");
         break;
            
      case 8:
        Logic.armstrongs(n);
        break;
      case 9:
        Logic.fib(n);
        break;
      case 10:
         System.exit(0);
         break;
   }
    }
   }
}