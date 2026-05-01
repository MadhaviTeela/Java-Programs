import java.util.*;
class Practice
{
     public static void main(String k[])
     {
                  Scanner sc = new Scanner(System.in);
          
                  System.out.println("Enter size of the array:");
                  int n = sc.nextInt();
                  int[] arr = new int[n];
                  for(int i = 0 ; i < n ; i++)
                  {
                           System.out.println("Enter arr["+i+"]");
                           arr[i] = sc.nextInt();
                  }
                  System.out.print("{");
                  for(int i = 0 ; i < n ; i++)
                  {
                            System.out.print(arr[i]);
                            if(i!=n-1)
                            {
                                     System.out.print(",");
                            }
                  }
        
                  System.out.print("}");
       }
}