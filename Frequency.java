import java.lang.*;
import java.util.Scanner;
class Frequency
{
    public static void main(String args[])
    {
    Scanner s = new Scanner(System.in);
    int arr[] = new int[10];
    int newarr[] = new int[10];
    System.out.println("Enter array elements:");
    for(int i = 0;i<arr.length;i++)
    {
        System.out.print("Enter data:");
        arr[i] = s.nextInt();
    }
    for(int i = 0;i<newarr.length;i++)
    {
        newarr[i] = -1;
    }
      freq(arr,newarr);
    }

    static void freq(int arr[],int newarr[])
    {
    for(int i = 0;i<arr.length;i++)
    {
        int count = 1;
        if(arr[i]!=-1)
        {
        for(int j = i+1;j<arr.length;j++)
        {
            if(arr[i] == arr[j])
            {
               count = count+1;
               arr[j] = -1;
            }
        }
        
        newarr[arr[i]] = count;
        }
    }
    for(int i = 0;i<newarr.length;i++)
    {
        System.out.println(i+"="+newarr[i]);
    }
    }
}