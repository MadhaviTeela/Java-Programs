import java.lang.*;
import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;
class Rooms
{ 
       String girls[][] = new String[5][5];
       String boys[][] = new String[5][4];
       Date[] checkInDates = new Date[20];
       Date[] checkOutDates = new Date[20];
       Scanner sc = new Scanner(System.in);
       public void details(String name,String gender,int num,Date checkInDate)
       {
            int index = num-1;
            checkInDates[index] = checkInDate;
            System.out.println("Room allocated successfully. Details:\n" + "name:"+name+"\ngender:"+gender+"\nRoom No.:"+num);
            System.out.println("checkinDate:"+checkInDate);
      }
     
       public void deallocation(String name,String gender,int n)
       {
               int index = n - 1;
               Date checkInDate = checkInDates[index]; // Retrieve check-in date
               checkInDates[index] = null; // Clear check-in date
               System.out.println("Enter check-out date (YYYY-MM-DD):");
               String checkOutDateString = sc.next();
               Date checkOutDate = parseDate(checkOutDateString);
               checkOutDates[index] = checkOutDate; 
               if(gender == "m")
               {
                          for(int j = 0;j<boys[0].length;j++)
                          {
                               if(boys[n-1][j] == name)
                               {
                                   boys[n-1][j] = null;
                               }
                          }
                       

                }
               else
               {
                          for(int j = 0;j<girls[0].length;j++)
                          {
                               if(girls[n-1][j] == name)
                               {
                                   girls[n-1][j] = null; 
                               }
                          }
                         
               }
               int bill = calculateBill(checkInDate,checkOutDate);
               
               System.out.println("Room deallocated successfully. Details:\n" + "name:"+name+"\ngender:"+gender+"\nBill:"+bill);

       }
       public Date parseDate(String dateString) {
        try {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            return format.parse(dateString);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
      }
       public int MaleHostel(String name,String gender)
       {
                      for(int i = 0;i<boys.length;i++)
                      {
                            for(int j = 0;j<boys[0].length;j++)
                            {
                                    if(boys[i][j] == null)
                                    {
                                         boys[i][j] = name;
                                         return i+1;
                                    }
                            }
                         

                      }
                      return 0;
       }
       public int FemaleHostel(String name,String gender)
       {
                      for(int i = 0;i<girls.length;i++)
                      {
                            for(int j = 0;j<girls[0].length;j++)
                            {
                                    if(girls[i][j] == null)
                                    {
                                         girls[i][j] = name;
                                         return i+1;
                                    }
                            }
                            
                      }
                      return 0;
       }

       public void allocation(String name,String gender)
       {
               
               if(gender=="m")
               {
                      int vacancy = MaleHostel(name,gender);
                      if(vacancy != 0){
                             Date checkInDate = new Date();
                             details(name,gender,vacancy,checkInDate);
                      }
                      else{
                          System.out.println("No vacant rooms");
                      }
                      
               }
               else
               {
                      int vacancy = FemaleHostel(name,gender);
                      if(vacancy != 0){
                             Date checkInDate = new Date();
                             details(name,gender,vacancy,checkInDate);
                      }
                      else{
                          System.out.println("No vacant rooms");
                      }
                     
               }
       }
       int calculateBill(Date checkindate,Date checkoutdate)
       {
                  long d = checkoutdate.getTime() - checkindate.getTime();
                  long days = d/(1000*60*60*24);
                  int bill = (int)(days*300);
                  return bill;
       }
      
} 
class RoomAllocation
{ 
   
     public static void main(String args[])
     {
          String customer;
          String gender;
          int room;
          int choice;
          Scanner s = new Scanner(System.in);
          System.out.println("1.CheckIn\n2.CheckOut");
          Rooms obj = new Rooms();
          System.out.println("Enter your choice:");
          choice = s.nextInt();
          do
          {
                s.nextLine();
                System.out.print("Enter your name:");
                customer = s.nextLine();
                System.out.print("Enter your gender(f/m):");
                gender = s.nextLine();
                switch(choice)
                { 
                     case 1:
                        
                         obj.allocation(customer,gender);
                         break;
                     case 2:
                           System.out.print("Enter your room no.:");
                           room = s.nextInt();
                          /* System.out.print("Enter the checkout date (YYYY-MM-DD): ");
                           String checkoutDateStr = scanner.nextLine();
                           Date checkoutDate = parseDate(checkoutDateStr);*/
                           obj.deallocation(customer,gender,room);
                           break;
                     case 3:
                           System.exit(0);
                     default:
                          System.out.println("Invalid choice");
                          
                }
                
                System.out.println("Enter your choice:");
                choice = s.nextInt();
          }while(choice!=3);
        
         
     }
   
}