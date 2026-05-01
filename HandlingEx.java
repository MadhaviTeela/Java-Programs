package Ex;
import java.lang.*;
public class HandlingEx 
{
            public void div(String s1,String s2) throws ArithmeticException,NumberFormatException
            {
                   int n1 = Integer.parseInt(s1);
                   int n2 = Integer.parseInt(s2);
                   int r = n1/n2;
                   System.out.println("Result:"+r);
             
                     
            }
}