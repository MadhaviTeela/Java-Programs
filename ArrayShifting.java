import java.util.Scanner;
class ArrayShifting
{
            public static void main(String args[])
            {
                       Scanner sc = new Scanner(System.in);
                       int[] arr = {1,2,3,4,5,6};
                       int[] B = new int[arr.length];
                       int n = arr.length;
                       System.out.println("Enter shifting:");
                       int p = sc.nextInt();
                       p = p%n; 
                       for(int i = p ; i < arr.length ; i++)
                       {
                               B[i - p] = arr[i];
                       }
                       for(int i = 0 ; i < p ; i++)
                       {
                               B[n-p+i] = arr[i];
                       }
                       for(int i = 0 ; i < B.length ; i++)
                       {
                               System.out.print(B[i]+" "); 
                       }

            }
}