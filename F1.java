import java.lang.*;
class Mul
{
      int a,b;
      void assign()
      {
         a = 3;b = 4;
      }
      void multiply()
      {
         int c = a*b;
      }
      
      void display()
      {
         System.out.println("Multiplication of two numbers is : "+a*b);
      }
      
}
class Add
{
      static int a = 5;
      int b = 6;
     
      static void sum()
      {
         System.out.println("static a value is : "+a);
         Add obj = new Add();//Rule 3
         System.out.println("Instance b value is : "+obj.b);
      }
      void imul() //Rule 4
      {
         Add.sum();

      }
      static void sub()
      {
         sum(); //Rule 1
      }
      void jmul()
      {
         imul(); //Rule 2
      }      
      
}
class F
{
      public static void main(String args[])
      {
            System.out.println("From Main method");
           // int a = 3,b = 4;
            //int b = 4;

            System.out.println("Hello world!");
           // System.out.println("Multiplication of two numbers is                     : "+a*b);

            Mul m = new Mul();
            m.assign();
            m.multiply();
            m.display();
            Add obj = new Add();
            //Add.sum();
            obj.imul();
            Add.sub();
            obj.jmul();
            System.out.println("End of Main method");
 
      }
}
