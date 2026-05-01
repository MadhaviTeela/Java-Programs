import java.lang.*;
import java.util.Scanner;
class Programs
{
    static void pattern()
    {
     for(int i=1;i<=5;i++)
     {
       for(int j = 1;j<=5;j++)
       {
         if(i==1 || j==3)
           System.out.print("* ");
         else 
           System.out.print("  ");
       }
       System.out.println();
     }
    }

    static void copy()
    {
       
     int a[] = {1,2,3};
     int m[] = a;
     for(int i = 0;i<m.length;i++)
      {
            System.out.println(m[i]);
       }
    }
    static void frequency(int j[])
    {
        int f[] = new int[j.length];
        for(int i=0;i<j.length;i++)
        {
            int count = 1;
            if(f[i]!=1)
            {
            for(int k=i+1;k<j.length;k++)
            {
                if(j[i]==j[k])
                {
                   count++;
                   f[k] = 1;
                }
            }
            System.out.println(j[i]+"-"+count);
            }
        }
           
    }
}
class Exe
{  
   public static void main(String args[])
   {
      int j[] = {1, 2, 3, 4, 5, 2, 3, 4, 1, 2, 3};
     // Programs.pattern();
      Programs.frequency(j);
   }
   
}