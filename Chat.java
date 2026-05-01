import java.lang.*;
import java.util.*;
class Chat{

static int digit_4(int arr[],int newarr[])
     {
          int flag = 0,count;
          for(int i = 0;i<arr.length;i++)
          {
              count = 0;
              if(newarr[arr[i]] == 0)
             {
              for(int j = i;j<arr.length;j++)
              {
                 if(arr[i]==arr[j])
                 {
                    count++;
                 }
              }
              newarr[arr[i]] = count;
              if(count == 4)
                  flag = 1;

             }
          }
          if(flag == 1)
               return 1;
          else
               return 0;
          
     }
     
     static int sequence(int arr[])
     {
         int res = 0;
         for(int i = 0;i<arr.length;i++)
         {
            if(arr[i+1] == arr[i]+1 && arr[i+2] == arr[i]+2)
            {
                 res = 1;
                 break;
            }
         }
         return res;
     }
     
     static int lucky(long m)
     {
          long temp = m;
          int arr[] = new int[10];
          int newarr[] = new int[10];
          int i = 9;
          while(m!=0)
          {
            arr[i] = (int)m%10;
            m = m/10;
            i--;
          }
          for(i = 0;i<newarr.length;i++)
          {
              newarr[i] = 0;
          }
          if(temp%2==0)
          {
             int s = sequence(arr);
             int r = digit_4(arr,newarr);
             if((s==1) || (r==1))
                return 1;
             else
                return 0;
          }
          else
              return 0;
         
     }
    System.out.print("Enter mobile number:");
            mobile = s.nextLong();
            d = Functions.lucky(mobile);
            if(d==1)
                System.out.println("The mobile number is fancy and lucky");
            else
                System.out.println("The mobile number is not fancy and lucky");
            





}