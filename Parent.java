class UserThread extends Thread
{
          public void run()
          {
                   for(int i = 0 ; i < 5 ; i++)
                   {
                          System.out.println("Child Thread");
                   }
                   
          }
}
class Parent
{
        public static void main(String args[])
        {
                 UserThread u = new UserThread();
                 u.start();
                 for(int i = 0 ; i < 5 ; i++)
                   {
                          System.out.println("Main Thread");
                   }
                 
     
        }
}