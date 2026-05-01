class Cse extends Thread
{
          Display d;
          String name;
          Cse(Display d,String name)
          {
                 this.d = d;
                 this.name = name;  
          }
          public void run()
          {
                  d.show(name);
          }
}
class Display
{
          //public synchronized void show(String name)
          public void show(String name)
          {
                      for(int i = 0 ; i < 5 ; i++)
                      {
                             //one lakh LOC
                              synchronized(this)
                              {
                              System.out.print("Good to see you:");
                              
                              try
                              {
                                     Thread.sleep(2000);
                              }
                              
                              catch(Exception e)
                              {
                                    System.out.println(e);
                              }
                              System.out.println(name);
                             }
                             //one lakh LOC
                      }
          }
}
class SynchroniseEx
{
            public static void main(String args[])
            {
                    Display d = new Display();
                    Cse c = new Cse(d,"mad");
                    c.start();
                    Cse c2 = new Cse(d,"hey");
                    c2.start();
            }
}