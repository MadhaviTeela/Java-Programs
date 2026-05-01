package in.ac.rguktn.cse4.controller;
import in.ac.rguktn.cse4.exceptions.*;
import in.ac.rguktn.cse4.utilities.Methods;
class UDETask
{
          public static void main(String k[])
          {
                try
                {
                     String name = k[0];   
                     String id = k[1]; 
                     String cls = k[2]; 
                     String mobile = k[3]; 
                     String[] hobbies = new String[k.length - 4];
                     System.arraycopy(k,4,hobbies,0,hobbies.length);
                     
                     Methods m = new Methods();
                     m.FindName(name);
                     m.FindId(id);
                     m.FindCls(cls);
                     m.FindMobile(mobile);
                    
                     m.FindHobbies(hobbies);
                     
                     
                } 
                catch(ArrayIndexOutOfBoundsException beo)
                   {
                          System.out.println("Enter  data through cmd prompt");
                   }
                catch(NumberFormatException ne)
                   {
                          System.out.println("Please pass Numerical value only");
                   }
                 catch(InvalidName ia)
                   {
                          System.out.println(ia.getMessage());
                   }
                catch(InvalidId ie)
                {
                         
                          System.out.println(ie.getMessage());
                } 
                
               
                
                catch(InvalidCls ce)
                {
                         
                          System.out.println(ce.getMessage());
                } 
                catch(InvalidMobile me)
                {
                         
                          System.out.println(me.getMessage());
                }
                
                catch(InvalidHobbies he)
                {
                         
                          System.out.println(he.getMessage());
                } 
                catch(Exception e)
                {
                           System.out.println("Something is wrong in the program");
                }
                //System.out.println("ok,good");
          }
}