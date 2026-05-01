class ABC
{
           public synchronized void afirst(PQR b)
           {
                   System.out.println("Thread 1 starts execution");
                   try
                   {
                         Thread.sleep(2000);
                   }
                   catch(Exception e)
                   {
                          System.out.println(e);
                   }
                   System.out.println("calling PQR last method");
                   b.blast();
           }
           public synchronized void alast()
           {
                   System.out.println("last method of ABC class");
           }
}
class PQR
{
           public synchronized void bfirst(ABC a)
           {
                   System.out.println("Thread 2 starts execution");
                   try
                   {
                         Thread.sleep(2000);
                   }
                   catch(Exception e)
                   {
                          System.out.println(e);
                   }
                   System.out.println("calling ABC last method");
                   a.alast();
           }
           public synchronized void blast()
           {
                   System.out.println("last method of PQR class");
           }
}

class Deadlock extends Thread
{
            ABC a = new ABC();
            PQR b = new PQR();
            public void run()
            {
                  b.bfirst(a);
            }
            public void jk()
            {
                     this.start();
                     a.afirst(b);
            }
            public static void main(String args[])
            {
                     Deadlock d = new Deadlock();
                     d.jk();
            }
            
}






