class Outer
{
      class Inn
      {
            void method()
            {
               System.out.println("Hello");
            }
      }
      void method2()
      {
           System.out.println("method 2");
           Inn i = new Inn();
           i.method();
      }
}

class Me
{    
     
      public static void main(String args[])
      {
           Outer o = new Outer();
            //o.Inn i = o.new Inn();
           //Inn.method(); 
           //Outer.Inn.method();
          // i.method();
           //new Outer().new Inn().method();
          o.method2();
      }     
}