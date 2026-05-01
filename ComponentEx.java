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
class Comp extends Frame
{
          Comp()
          {
                 setTitle("Event Handling");
                 setVisible(true);
                 setSize(700,300);
                 setBackground(Color.magenta);
                 Label l = new Label("Enter:",Label.CENTER);
                 Label l2 = new Label();
                 l2.setText("Enter name:");
                 l2.setAlignment(Label.RIGHT);
    
                 add(l2);
                 add(l);
                 /*Button b = new Button();
                 b.setLabel("click");
                 b.setBounds(10,10,100,100);
                
                 Button b1 = new Button("click here");
                 b1.setBounds(110,120,100,100);
                
                 Label l2 = new Label();
                 add(b);
                 add(b1);
                 add(l2);*/
                 /*TextField t1 = new TextField("Enter your name:");
                 t1.setEchoChar('*');
                 add(t1);*/
                /* TextArea ta = new TextArea("Address");
                 ta.setBounds(100,100,300,400);
                 add(ta); */
                 /*Choice ch = new Choice();
                 ch.add("cse");
                 ch.add("ece");
                 ch.add("mech");
                 System.out.println(ch.getItemCount());

                 
                 add(ch);*/
                 /*List ch = new List(2);
                 ch.add("cse");
                 ch.add("ece");
                 ch.add("mech");
                 ch.add("cse");
                 ch.add("ece");
                 ch.add("mech");
                 ch.add("cse");
                 ch.add("ece");
                 ch.add("mech");
                 
                 
                 ch.add("cse");
                 ch.add("ece");
                 ch.add("mech");
                 
                 ch.setBounds(100,100,300,400);
                 add(ch);*/
                 /*Checkbox c = new Checkbox();
                 Checkbox c1 = new Checkbox("check");
                  Checkbox c2 = new Checkbox("click",true);
                 c.setBounds(50,10,30,40);
                 c1.setBounds(100,20,30,40);
                 c2.setBounds(150,30,30,40);
                 add(c);
                 add(c1);
                 add(c2);*/
                /* CheckboxGroup gender = new CheckboxGroup();
                 
                 Checkbox m = new Checkbox("male",true,gender);
                 Checkbox f = new Checkbox("female",true,gender);
                 Checkbox o = new Checkbox("others",true,gender);
                 m.setBounds(50,10,30,40);
                 f.setBounds(100,20,30,40);
                 o.setBounds(150,30,30,40);
                 add(m);
                 add(f);
                 add(o);*/
                 addWindowListener(new WindowAdapter(){
                         public void windowClosing(WindowEvent we)
                         {
                                 System.exit(0);
                         }
                 });
                 
          }
}
class ComponentEx
{
          public static void main(String args[])
          {
                 Comp c = new Comp();
               
          }
}