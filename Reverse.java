import java.lang.*;
import java.util.Scanner;

class Reverse
{    
     public static void main(String args[])
     {
     int arr[] = new int[6];
     int i,n = arr.length;
     Scanner s = new Scanner(System.in);
     for (i=0;i<6;i++){
        System.out.println("Enter ele:");
        arr[i] = s.nextInt();
     }
     for(i=n/2;i<4;i++)
     {
         int temp;
         temp = arr[i];
         arr[i] = arr[5];
         arr[5] = temp;
     }
     
     for (i=0;i<6;i++){
        System.out.println(arr[i]);
        
     }
     }
}