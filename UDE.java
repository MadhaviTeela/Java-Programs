import java.util.Scanner;
public class UDE extends Exception
{
          UDE(String s)
          {
                super(s);
          }
          public static void main(String args[])
          {
                       Scanner s = new Scanner(System.in);
                       try
                       {
                                 
                                 System.out.println("Enter your age:");
                                 int age = s.nextInt();
                                 s.nextLine();
                                 if(age < 19)
                                 {
                                        throw new UDE("Please Enter more than 19");
                                 }
                                 System.out.println("Your age:"+age);
                                 
                                 System.out.println("Enter your roll number:");
                                 String rno = s.nextLine();
                                 if(rno.length() != 7)
                                 {
                                        throw new UDE("Your roll.no length should be equal to 7");
                                 }
                                
                                 System.out.println("Your roll.no:"+rno);
                        }
                        catch(UDE ude)
                        {
                                System.out.println(ude.getMessage());
                        }
                        
                        catch(Exception e)
                        {
                                 System.out.println("There is problem in the Input");
                        }
          }
}