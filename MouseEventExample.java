import java.awt.*;
import java.awt.event.*;
class MouseListeners extends Frame implements MouseListener
{
             MouseListeners()
             {
                   
                 setTitle("Event Handling");
                 setVisible(true);
                 setSize(700,300);
                 setBackground(Color.gray);
                 addMouseListener(this); // Listener class object
                 addWindowListener(new WindowAdapter(){
                           public void WindowClosing(WindowEvent we)
                           {
                                 System.exit(0);
                           }
                 }
                 );
             }
             public void mouseClicked(MouseEvent me)
             {
                    System.out.println("Mouse clicked:"+me.getX()+","+me.getY());
             }
             public void mousePressed(MouseEvent me)
             {
                    System.out.println("Mouse Pressed:"+me.getX()+","+me.getY());
             }
             public void mouseReleased(MouseEvent me)
             {
                    System.out.println("Mouse Released:"+me.getX()+","+me.getY());
             }
             public void mouseEntered(MouseEvent me)
             {
                    System.out.println("Mouse Entered:"+me.getX()+","+me.getY());
             }
             public void mouseExited(MouseEvent me)
             {
                    System.out.println("Mouse Exited:"+me.getX()+","+me.getY());
             }
}
class MouseEventExample
{
           public static void main(String args[])
           {
                  new MouseListeners();
           }
              
}