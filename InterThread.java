class Cse2 extends Thread
{
            int total  = 0;
            public void run()
            {
                     synchronized(this)
                     {
                     for(int i = 0 ; i <= 10 ; i++)
                     {
                             total+=i;
                     }
                     this.notify();
                     }
            }
}
class InterThread
{
           public static void main(String args[]) throws Exception
           {
                       Cse2 c = new Cse2();
                       c.start();
                       //Thread.sleep(1000);     //not recommended approach
                       //c.join();    //Need to wait until child thread completes irrespective of unnecessary also
                       synchronized(c)
                       {
                       c.wait();
                       System.out.println("Total:"+c.total);
                       }
           }
}