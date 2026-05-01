package in.ac.rguktn.cse4.utilities;
import in.ac.rguktn.cse4.exceptions.*;
public class Methods
{
         public void FindName(String s) throws InvalidName
         {
                 if(s.length() < 3)
                 {
                        throw new InvalidName("Name contains minimum of 3 chatacters");
                 }
                 
                /* else
                 {
                        System.out.println("ok,good");
                 }*/
         }
         public void FindId(String s) throws InvalidId
         {
                 String dig = s.substring(3);
                 String batch = s.substring(1,3);
                 if(s.charAt(0) != 'N' && s.charAt(0) != 'n')
                 {
                        throw new InvalidId("Id should starts with N or n");
                 }
                 
                 else if(!(batch.equals("20")))
                 {
                        throw new InvalidId("Your are not from 20 batch");
                 }
                 
                 else if(dig.length() != 4)
                 {
                        throw new InvalidId("Invalid Id");
                 }
           
         }
         public void FindCls(String s) throws NumberFormatException,InvalidCls
         {
                 int c = Integer.parseInt(s);
                 if((c < 1) || (c > 6))
                 {
                        throw new InvalidCls("Classes are only from 1 to 6");
                 }
                 
           
         }
         public void FindMobile(String s) throws NumberFormatException,InvalidMobile
         {
                 long num = Long.parseLong(s);
                 String n = Long.toString(num);
                 if(n.length() != 10)
                 {
                        throw new InvalidMobile("Invalid Mobile number");
                 }
                else
                 {
                        System.out.println("ok,good");
                 }
                 
           
         }
         public void FindHobbies(String hobbies[]) throws InvalidHobbies 
         {
                 if(hobbies.length < 2)
                 {
                        throw new InvalidHobbies("Please provide atleast two hobbies");
                 }
         }
         

}