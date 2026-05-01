class A
{
    /* A()
    {
        
         System.out.println(" A class constructor");
        
    }*/
    A(int a,int b)
    {
         //this();
         super();
         System.out.println(" A class parametrised constructor");
        
    }
     void m1()
    {
          System.out.println(" A class m Method");
    }
}
class B extends A
{
    B()
    {
         //this();
         super();
         System.out.println(" B class constructor");
        
    }
    B(int a,int b)
    {
         //this();
         super(5,6);
         System.out.println(" B class parametrised constructor");
        
    }
    void m2()
    {
          System.out.println(" B class m Method");
    } 
}
class Dconstructor
{
     public static void main(String args[])
     {
             B b = new B();
             b.m2();
             b.m1();
     }
}