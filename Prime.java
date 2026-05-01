import java.lang.*;
import java.util.Scanner;
class Prime_logic
{
     static void logic(int low,int up)
       {
         int i,j;
         for (i = low ; i <= up ; i++)
           {
              if(i>1)
                {
                  for(j = 2;j < i;j++)
                      {
                        if(i%j==0)
                           break;
                      }
                  if(j==i)
                     System.out.println(i);
                 }
           }


       }  
}
class Prime
{ 
     public static void main(String args[])
     {
     Scanner m = new Scanner(System.in);
     System.out.print("Enter min num in the range:");
     int low = m.nextInt();
     System.out.print("Enter max num in the range:");
     int up = m.nextInt();
     Prime_logic.logic(low , up);
     }
}