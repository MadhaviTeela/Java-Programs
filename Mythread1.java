class cse extends Thread
//class cse implements Runnable
{
           public void run()
           {
                  /* for(int i = 0 ; i < 5 ; i++)
                   {
                           System.out.println("child thread");
                           try
                           {
                                 Thread.sleep(3000);
                           }
                           catch(Exception e)
                           {


                           }
                   }*/
                  try
                   {
                         for(int i = 0 ; i < 5 ; i++)
                         {
                                  
                           System.out.println("child thread");
                            Thread.sleep(2000);
                          }
                   }
                   
                    catch(Exception e)
                    {
                           System.out.println("Interupt occured");
                    }
           }
}
class Mythread1
{
           public static void main(String args[]) throws Exception
           {
                   /*cse c = new cse();
                   Thread t = new Thread(c);
                   t.start();
                   for(int i = 0 ; i < 5 ; i++)
                   {
                           System.out.println("main thread");
                   }*/
                   /*System.out.println("Present executing thread:"+Thread.currentThread().getName());
                   
                   System.out.println("Present executing child thread:"+c.getName());
                   Thread.currentThread().setName("mad");
                   
                   System.out.println("Present executing thread:"+Thread.currentThread().getName());
                   
                   System.out.println(10/0);
                   
                   System.out.println("Present executing thread Priority:"+Thread.currentThread().getPriority());
                   
                   System.out.println("Present executing child thread Priority:"+c.getPriority());
                   c.setPriority(6);
                   System.out.println("Present executing child thread Priority:"+c.getPriority());*/
                 /*  c.setPriority(9);
                   c.start();
                    for(int i = 0 ; i < 5 ; i++)
                   {
                           System.out.println("main thread");
                   }*/
                   //cse c = new cse();
                   //c.start();
                   //c.interrupt();
                  // c.join(); //main thread will waits until c thread completes
                  // c.join(10000); //main thread will waits 10 sec
                  /* for(int i = 0 ; i < 5 ; i++)
                   {
                           System.out.println("main thread");
                   }*/
                    System.out.println("main thread is Daemon:"+Thread.currentThread().isDaemon());
                   // Thread.currentThread().setDaemon(true);
                    /*cse c = new cse();
                    c.start();
                    System.out.println("child thread is Daemon:"+c.isDaemon());
                    c.setDaemon(true);
                    
                    System.out.println("child thread is Daemon:"+c.isDaemon());*/
                    //Termination 
                    cse c = new cse();
                    c.setDaemon(true);
                    c.start();
                    Thread.sleep(2000);
                    System.out.println("End of main thread");
                    
           }
}