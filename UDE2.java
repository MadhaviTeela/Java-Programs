public class UDE2
{
           public static void main(String args[])
           {
                  try
                  {
                      String s1 = args[0];
                      FindAge f = new FindAge();
                      f.decide(s1);
                   }
                   catch(ArrayIndexOutOfBoundsException beo)
                   {
                          System.out.println("Enter  data through cmd prompt");
                   }
                   catch(NumberFormatException ne)
                   {
                          System.out.println("Please pass Integer value only");
                   }
                   catch(InvalidAge ia)
                   {
                          System.out.println(ia.getMessage());
                   }
                   catch(Exception e)
                   {
                          System.out.println("There is something wrong");
                   }  
           }
}