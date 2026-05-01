import java.applet.Applet;
public class Myapplet extends Applet
{
             public void init()
             {
                    System.out.println("init method");
             }
             public void start()
             {
                    System.out.println("start method");
             }
             public void stop()
             {
                    System.out.println("stop method");
             }
             public void destroy()
             {
                    System.out.println("destroy method");
             }
}