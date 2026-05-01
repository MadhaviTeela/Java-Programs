import Ex.HandlingEx;

class Throwexample
{
             public static void main(String k[])
             {
                 try
                 {
                    String s1 = k[0];
                    String s2 = k[1];
                    HandlingEx ex = new HandlingEx();
                    ex.div(s1,s2);
                 }
                 catch(ArithmeticException ae)
                 {
                         System.out.println("Don't enter 0 as denominator");
                 }
                 catch(NumberFormatException ne)
                 {
                         System.out.println("Don't enter strings");
                 }
                 catch(ArrayIndexOutOfBoundsException abe)
                 {
                         System.out.println("Enter inputs through cmd promt");
                 }
             }
}