import java.awt.*;
import java.awt.event.*;
class KeyListeners extends Frame implements KeyListener
{
             KeyListeners()
             {
                   
                 setTitle("Event Handling");
                 setVisible(true);
                 setSize(700,300);
                 setBackground(Color.gray);
                 addKeyListener(this); // Listener class object
                 addWindowListener(new WindowAdapter(){
                           public void WindowClosing(WindowEvent we)
                           {
                                 System.exit(0);
                           }
                 }
                 );
             }
             public void keyPressed(KeyEvent ke)
             {
                    System.out.println("Key Pressed:"+ke.getKeyChar());
             }
             public void keyReleased(KeyEvent ke)
             {
                    System.out.println("Key Released:"+ke.getKeyChar());
             }
             public void keyTyped(KeyEvent ke)
             {
                    System.out.println("Key Typed:"+ke.getKeyChar());
             }
             
}
class KeyEventExample
{
           public static void main(String args[])
           {
                  new KeyListeners();
           }
              
}