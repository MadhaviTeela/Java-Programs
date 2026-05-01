import java.io.*;
public class DynamicInput
{
                 public static void main(String args[])
                 {
                      
                        try
                        {
                             /* BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                              System.out.println("Enter some text:");
                              String s = br.readLine();
                               System.out.println("Enter your age:");
                              String age = br.readLine();
                              System.out.println(age);
                              System.out.println("Enter your age:");
                              String age1 = br.readLine();
                              System.out.println(age1);
                              System.out.println("Enter your age:");
                              String age2 = br.readLine();
                              System.out.println(age2);
                              int a = Integer.parseInt(age);
                              
                              int b = Integer.parseInt(age1);
                              int sum = a+b;
                              System.out.println("sum:"+sum); */
                               /*BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                              
                              System.out.println("Enter your name:");
                                String name = br.readLine();
                                
                              System.out.println("Enter your pwd:");
                               String pw = br.readLine();
                               if(name.equals("cse") && pw.equals("123"))
                               {
                                     System.out.println("Login successful");
                               }
                               else
                               {
                                     System.out.println("Login fail");
                               }*/
                               Console c = System.console();
                               String n = c.readLine("Enter usn:");
                               char[] pwd = c.readPassword("Enter pwd:");
                               String pw = new String(pwd);
                               if(n.equals("cse") && pw.equals("123"))
                               {
                                     System.out.println("Login successful");
                               }
                               else
                               {
                                     System.out.println("Login fail");
                               }
                     
                        }
                        catch(Exception e)
                        {
                                System.out.println(e);
                        }
        
                 }
}