 import java.lang.*;
import java.util.*;

class Functions
{
     
     static int days(String month)
     {int n;
      switch(month)
      {
         case "1":  case "january":
         case "3":  case "march":
         case "5":  case "may":
         case "7":  case "july":
         case "8":  case "august": 
         case "10":  case "october":
         case "12":  case "december":
              n = 31;
              break;
         
         case "4":  case "april":
         case "6":  case "june":
         case "9":  case "september":
         case "11":  case "november":
              n = 30;
              break;
        
         case "2":
         case "february":
             n = 28;
             break;
         default:
             n = 0;
      }
         return n;
     }

     static int number(String m)
     {
       int n = m.length()-1;
       int ci = 0,cd = 0 , flag =0;
       for(int i = 0;i<n;i++)
       {
         if(m.charAt(i)<m.charAt(i+1))
            ci++;
         else if(m.charAt(i)>m.charAt(i+1))
            cd++;
         else{
            flag = 1;
            break;
         }
           
       }
       if(ci == n)
          return 1;
       else if(cd == n)
          return 2;
       else
           return 0;
     }
     static boolean digit_4(int arr[],int newarr[])
     {
            int flag = 0;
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
                 if(newarr[i]>=4)
                 {
                     flag = 1;
                     break;
                 }
             }
          
          if(flag == 1)
               return true;
          else
               return false;
          
          
     }
     
     static boolean sequence(int arr[])
     {
         boolean res = false;
         for(int i = 0;i<arr.length-2;i++)
         {
            if((arr[i+1] == arr[i]+1) && (arr[i+2] == arr[i]+2))
            {
                 res = true;
                 break;
            }
         }
         return res;
     }
     
     static int lucky(long m)
     {
          long temp = m;
          String value = Long.toString(m);
          int arr[] = new int[10];
          int newarr[] = new int[10];
          int i;
          for(i = 0;i<value.length();i++)
          {
              arr[i] = (int)(value.charAt(i)-'0');
          }
   
          for(i = 0;i<newarr.length;i++)
          {
              newarr[i] = -1;
          }
          if(temp%2==0)
          {
             boolean s = sequence(arr);
             System.out.println(s);
             boolean r = digit_4(arr,newarr);
             System.out.println(r);
             System.out.println(s||r);
             if(s || r)
                return 1;
             else
                return 0;
          }
          else
              return 0;
         
     }

}

class Challenge
{
    public static void main(String args[])
    {
      Scanner s = new Scanner(System.in);
      System.out.println("****Menu card****\n1.NO.of days in a month\n2.number verification\n3.Lucky number or not\n4.Exit(0)\n");
    
      String month,mon,num;
      int d;
      long mobile;
      while(true)
      {
      System.out.print("Enter your option:");
      int op = s.nextInt();
      switch(op)
      {
         case 1:
            System.out.print("Enter month's name or number:");
            s.nextLine();
            month = s.nextLine();
            mon = month.toLowerCase();
            d = Functions.days(mon);
            System.out.println("Days:"+d);
            break;
         
         case 2:
            System.out.print("Enter a number:");
            s.nextLine();
            num = s.nextLine();
            d = Functions.number(num);
           // System.out.println(d);
            if(d==1)
               System.out.println(num+" is increasing order");
            else if(d==2)
               System.out.println(num+" is decreasing order");
            else
               System.out.println(num+" is combination of numbers");
            break;
         
         case 3:
            
            System.out.print("Enter mobile number:");
            mobile = s.nextLong();
            d = Functions.lucky(mobile);
            if(d==1)
                System.out.println("The mobile number is fancy and lucky");
            else
                System.out.println("The mobile number is not fancy and lucky");
            
            break;
          case 4:
              System.exit(0);
          default:
              System.out.println("Invalid choice");           
      }
      }
    }
}