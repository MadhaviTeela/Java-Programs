/*class AM implements Runnable
{
         public void run()
         {
                  for(int i = 0 ; i < 5 ; i++)
                  {
                         System.out.println("hello");
                  }
         }
}*/
class Imulti
{
         public static void main(String args[])
         {
                 //AM a = new AM();
                 //Thread t = new Thread(a);
                 //t.start();
                /* Runnable obj = new Runnable()
                 {
                         public void run()
                      {
                  for(int i = 0 ; i < 5 ; i++)
                  {
                         System.out.println("hello");
                  }
                      }
                 };*/
                 Runnable obj = () ->
                 {
                        for(int i = 0 ; i < 5 ; i++)
                        {
                             System.out.println("hello");
                        }
                  
                    
                 };
                // AM a = new AM();
                 Thread t = new Thread(obj);
                 t.start();
         }
}