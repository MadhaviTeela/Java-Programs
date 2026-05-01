import java.awt.*;
import java.awt.event.*;
//class ExWindow implements WindowListener
/*class ExWindow extends WindowAdapter
{
           public void windowActivated(WindowEvent we)
           {
                   System.out.println("Window Activated");    
           }
           public void windowDeactivated(WindowEvent we)
           {
                   System.out.println("Window Deactivated");    
           }
           public void windowIconified(WindowEvent we)
           {
                   System.out.println("Normal state to minimize state");    
           }
           public void windowDeiconified(WindowEvent we)
           {
                   System.out.println("Minimize state to normal state");    
           }
           public void windowClosing(WindowEvent we)
           {
                   System.out.println("Window closed");
                   System.exit(0);    
           }
           public void windowClosed(WindowEvent we)
           {
                   System.out.println("Window closed from window closed method");    
           }
           public void windowOpened(WindowEvent we)
           {
                   System.out.println("Window opened");    
           }
}*/
class Event1 extends Frame
{
          Event1()
          {
                 setTitle("Event Handling");
                 setVisible(true);
                 setSize(700,300);
                 setBackground(Color.green);
                 addWindowListener(new WindowAdapter(){
                 
                    public void windowClosing(WindowEvent we)
                    {
                        System.out.println("Window closed");
                        System.exit(0);    
                    }
                 }
                );
              //Ananymous Inner cls
          }
         /* setTitle("Event Handling");
          setVisible(true);
          setSize(700,300);
          setBackground(Color.green);
          addWindowListener(new ExWindow());*/
}
class MainEventEx
{
          public static void main(String args[])
          {
                 Event1 e = new Event1();
                 e.setTitle("Event Handling");
                 e.setVisible(true);
                 e.setSize(700,300);
                 e.setBackground(Color.green);
                 e. addWindowListener(new ExWindow());
          }
}