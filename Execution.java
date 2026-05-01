class Swapping
{  
      void swap_method1(int x,int y)
         {   
             System.out.println("From method 1");
             int temp;
             temp = x;
             x = y;
             y = temp;
             display(x,y);
         }
       void swap_method2(int x, int y)
           {
              System.out.println("From method 2");
              x = x+y;
              y = x-y;
              x = x-y;
              display(x,y);
           }
        void swap_method3(int x,int y )
            {
               System.out.println("From method 3");
               x = x^y;
               y = x^y;
               x = x^y;
               display(x,y);
            }
        static void display(int a,int b)
            {
              System.out.println("Numbers after swapping:");
              System.out.println(a);
              System.out.println(b);
              
            }
        void dis()
          { 
              System.out.println("Hello");
              display(3,4);
          }
}

class Execution
{     
      public static void main(String args[])
           {
               int x = Integer.parseInt(args[0]);
               int y = Integer.parseInt(args[1]);
               Swapping s = new Swapping();
               //s.swap_method1(x,y);
               //s.swap_method2(x,y);
               Swapping.display(2,3);
           }
}
