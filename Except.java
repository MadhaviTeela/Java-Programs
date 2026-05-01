import java.util.*;
class Except 
{
            public Except()
                         {
                         }
             static void calculate() throws Exception
            {
                      System.out.println("Inside calculate method");
                      System.out.println("value"+(10/0));
            }
            public static void main(String args[]) throws ArithmeticException
            {
                         /*Scanner sc = new Scanner(System.in);
                         System.out.println("Enter value:");
                         
                         try
                         {
                               int n = sc.nextInt();
                               int d = 535/n;
                               System.out.println("value:"+d);
                         }
                         catch(ArithmeticException e)
                         {
                               System.out.println("n value should be non-zero");
                         }
                         catch(InputMismatchException e)
                         {
                                System.out.println("n value should be integer");
                         }*/
                         
                        // throw new Except();
                       // Thread.sleep(-1000);
                       /* try
                        {
                                 calculate();
                        }
                        catch(ArithmeticException e)
                        {
                                System.out.println("not crt");;
                        }*/
                        calculate();
                      
                       
                       
                          
            }
}