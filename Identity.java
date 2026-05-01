import java.lang.*;
import java.util.Scanner;
class Id_number
{
    void scanner(String id)
    {
      System.out.println("Your id number is:"+id);
    }
    void direct_approach()
    {
     System.out.println("My id number is : N200732");
    }
}

class Identity
{
   public static void main(String args[])
   {
      Id_number obj = new Id_number();
      obj.direct_approach();
      String id;
      Scanner s = new Scanner(System.in);
      System.out.print("Enter your id number:");
      id = s.nextLine();
      obj.scanner(id);
   }
}