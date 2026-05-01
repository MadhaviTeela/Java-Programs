class A1
{
       int a;
       int b = 20;
       void display()
       {
                System.out.println("c1 display");
               // System.out.println("a:"+a+"b:"+b);
       }
}
class A2 extends A1
{
      char d = 'g';
      int a,b;
      void show()
      {
               System.out.println("c2 show");
      }
      void display ()
      {
                //b = x;
                //super.a = y;
                System.out.println("values a:"+" " +a+" "+"b:"+b+"in this class a value:"+this.a);
                //super.display2(10,20);
      }
}
class A3 extends A2
{
      float f = 1.2f;
      void showing()
      {
               System.out.println("c3 show");
      }
      void display3()
      {
                System.out.println("c3 display");
      }
}
class A4 extends  A2
{
      int f = 1;
      void showing4()
      {
               System.out.println("c4 show");
      }
      void display4()
      {
                System.out.println("c4 display");
      }
}
class Ainheritance
{
          public static void main(String args[])
          {
                  //C2 obj = new C2();
                  /*C3 obj3 = new C3();
                  C4 obj4 = new C4();
                  obj3.show();
                  obj4.show();
                  obj3.display();
                  obj4.display();*/
                  //System.out.println("private"+obj.b);
                 // obj.display();
                 // obj3.display();
                  //obj4.display();
                  //obj.display(5,6);
                  //obj.display();
                /*C1  a = new C1();
                C2 b = new C2();
                b = a;
                a.display();
                a.show();*/
                System.out.println("Hello Java world!");
                
          }


}