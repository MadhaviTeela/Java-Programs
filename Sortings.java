import java.lang.*;
import java.util.Scanner;
class Techniques
{      
       static int i,j,temp,min;

       static void bubble1(int arr[])
       {
          for(i = 0;i<arr.length-1;i++)
          {
             for(j = 0;j<arr.length-1;j++)
             {
               if(arr[j]>arr[j+1])
               {
                  temp = arr[j];
                  arr[j] = arr[j+1];
                  arr[j+1] = temp;
               }
             }
          }
          System.out.println("\nAfter Bubble sort-1 :");
          display(arr,arr.length);
       }

       static void bubble2(int arr[])
       {
          for(i = 0;i<arr.length-1;i++)
          {
             int flag = 0;
             for(j = 0;j<arr.length-1-i;j++)
             {
               if(arr[j]>arr[j+1])
               {
                  temp = arr[j];
                  arr[j] = arr[j+1];
                  arr[j+1] = temp;
                  flag = 1;
               }
             }
             if(flag == 0)
                 break;
          }
          System.out.println("\nAfter Bubble sort-2 :");
          display(arr,arr.length);
       }
       static void selection(int arr[])
       {
         for(i=0;i<arr.length - 1;i++)
         {
           min = i;
           for(int j= i+1 ; j<arr.length ;j++)
           {
              if(arr[j]<arr[min])
              {
                 min = j;
              }
           }
           temp = arr[i];
           arr[i] = arr[min];
           arr[min] = temp;
         }
         System.out.println("\nAfter selection sort:");
         display(arr,arr.length);
       }
       
       static void insertion(int arr[])
       {
         for(i = 1 ; i < arr.length ; i++)
         {
           temp = arr[i];
           j = i-1;
           while(j>=0 && arr[j]>temp)
           {
             arr[j+1] = arr[j];
             j--;
           }
           arr[j+1] = temp;
         }
         System.out.println("\nAfter insertion sort:");
         display(arr,arr.length);
       }

       static void dup_remove(int arr[])
       {
           int n = arr.length;
           for(i = 0;i<n-1;i++)
           {
              for(j = i+1;j<n ; j++)
              {
                if(arr[i] == arr[j])
                {
                   for(int k = j;k<n-1;k++)
                   {
                      arr[j] = arr[j+1];
                   }
                   n--;
                    
                }
              }
           }
           System.out.println("\nThe elements after removing duplicates:");
           display(arr,n); 
       }
       
       static void display(int arr[],int n)
       {
         for(i = 0;i<n ;i++)
         {
           System.out.print(arr[i]+"\t");
         }
       }
}
class Sortings
{
    public static void main(String args[])
    {
    Scanner s = new Scanner(System.in);
    System.out.print("Enter no.of elements:");
    int n = s.nextInt();
    int arr[] = new int[n];
    for(int i = 0 ; i < n ; i++)
    {
       System.out.print ("Enter data:");
       arr[i] = s.nextInt();
    }
    
    //Techniques.insertion(arr);
    //Techniques.bubble1(arr);
    //Techniques.bubble2(arr);
    // Techniques.dup_remove(arr);
     //Techniques.selection(arr);
   
    }
}