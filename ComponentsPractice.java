import java.awt.*;
import java.awt.event.*;
class EComponents extends Frame
{
              EComponents()
              {
                      setTitle("Components");
                      setBackground(Color.magenta);
                      setSize(1000,1000);
                      setVisible(true);
                      setLayout(null);
                      Label lb = new Label("Examples",Label.LEFT);
                      lb.setBounds(50,150,50,50);
                      add(lb);
                     
                      Button b = new Button();
                      b.setLabel("click");
                      b.setBounds(50,200,100,50);
                      b.setBackground(Color.gray);
                      add(b);
              
                      TextField tf = new TextField("Enter your name:",5);
                      tf.setEditable(false);
                      tf.setBounds(50,280,100,50);
                      add(tf);
   
                      TextArea ta = new TextArea("Address");
                      ta.setEditable(true);
                      ta.setBounds(50,350,150,200);
                      ta.setBackground(Color.yellow);
                      ta.setRows(5);
                      ta.setColumns(5);
                      //ta.setScrollbar(Scrollbar_VERTICAL_ONLY);
                      add(ta);
              
                      Choice c = new Choice();
                      c.add("cse");
                      c.add("ece");
                      c.add("mech");
                      c.add("eee");
                      c.add("mme");
                      c.setBounds(300,350,150,30);
                      add(c);
              
          
                      List ls = new List();
                      ls.add("cse");
                      ls.add("ece");
                      ls.add("mech");
                      ls.add("eee");
                      ls.add("mme");
                      ls.setBounds(300,400,150,30);
                      add(ls);

                      Checkbox c1 = new Checkbox("one",true);
                      Checkbox c2 = new Checkbox("two");
                      Checkbox c3 = new Checkbox("three");
                      Checkbox c4 = new Checkbox("four");
                      Checkbox c5 = new Checkbox();
                      c5.setLabel("five");
                      c1.setBounds(300,450,40,30);
                      c2.setBounds(340,450,40,30);
                      c3.setBounds(380,450,40,30);
                      c4.setBounds(420,450,40,30);
                      c5.setBounds(460,450,40,30);
                      add(c1);
                      add(c2);
                      add(c3);
                      add(c4);
                      add(c5);

                      CheckboxGroup cb = new CheckboxGroup();
                      Checkbox rb1 = new Checkbox("male",true,cb);
                      Checkbox rb2 = new Checkbox("female",true,cb);
                      Checkbox rb3 = new Checkbox("others",true,cb);
                      rb1.setBounds(300,470,50,30);
                      rb2.setBounds(350,470,50,30);
                      rb3.setBounds(400,470,50,30);
                      add(rb1);add(rb2);add(rb3);
  
                      Scrollbar sb = new Scrollbar();
                      add(sb);
                      sb.setBounds(300,500,50,50);

                      addWindowListener(new WindowAdapter(){
                            public void windowClosing(WindowEvent we)
                            {
                                   System.exit(0);

                            }

                      });
              }
              public void paint(Graphics g) 
              {
                     Font f = new Font("ARIAL",Font.BOLD,45);
                     g.setFont(f);
                     setForeground(Color.black);
                     g.drawString("Components List",100,100);
              }
}
public class ComponentsPractice
{
             public static void main(String args[])
             {
                      EComponents ec = new EComponents();
             }
}