import java.lang.*;
import java.util.Scanner;
import java.util.Arrays;
class Even
{
    static void displayeven(int j[])
    { 
      System.out.println("Even numbers in the array:");
      for(int i = 0;i<j.length;i++)
      {
         if(j[i]%2==0)
           System.out.println(j[i]);
      }
    }
    static void sorting(int arr[])
    {             
             int temp;
             for(int i = 0;i<arr.length;i++)
             {

                   for(int j = 0;j<=arr.length-3;j++)
                   {
                       if(arr[j]>arr[j+2])
                       {
                              temp = arr[j];
                              arr[j] = arr[j+2];
                              arr[j+2] = temp;
                       }

                   }
             }
    }

    static void display(int arr[])
    {
           for(int i = 0;i<arr.length;i++)
           {
                       System.out.print(arr[i]+"\t");

           }
    }
}
class Odd
{
    static void displayodd(int j[])
    {
      System.out.println("Odd numbers in the array:");
      for(int i = 0;i<j.length;i++)
      {
         if(j[i]%2!=0)
           System.out.println(j[i]);
      }
    }
    //static int[] arr(int j[])
    //{
       //int l[] = j;
       //return l;
       //StringBuilder s = new StringBuilder("{");
       //for(int i = 0 ; i<j.length;i++)
      // {
        // s.append(j[i]);
         //if(i<j.length-1)
             //s.append(",");
       //}
      // s.append("}");
      // System.out.println(s.toString());
       //return s;
   // }

}

class Array
{
  public static void main(String args[])
  {
      Scanner s = new Scanner(System.in);
      int j[] = new int[5];
      System.out.println("Enter array elements:");
      for(int i = 0;i<j.length;i++)
      {
         j[i] = s.nextInt();
      }
     // Even.displayeven(j);
      //Odd.displayodd(j);
      //Odd a = new Odd();
     // int[] result = Odd.arr(j);
      //System.out.println(result);
      //Odd.arr(j);
        Even.sorting(j);
        Even.display(j);
  }
}