import java.awt.*;
import java.awt.event.*;
import java.awt.BorderLayout;
class BL extends Frame
{
        BL()
        {
                 setTitle("Event Handling");
                 setVisible(true);
                 setSize(700,300);
                 setBackground(Color.gray);


                 /*BorderLayout b = new BorderLayout();
                   BorderLayout b = new BorderLayout(10,10);
                 setLayout(b);
                 Button b1 = new Button("North");
                 Button b2 = new Button("East");
                 Button b3 = new Button("South");
                 Button b4 = new Button("West");
                 Button b5 = new Button("Center");
                 add(b1,BorderLayout.NORTH); //we use class name.var because it it static
                 add(b2,BorderLayout.EAST); 
                 add(b3,BorderLayout.SOUTH);
                 add(b4,BorderLayout.WEST);
                 add(b5,BorderLayout.CENTER);*/

                 
                 //FlowLayout b = new FlowLayout();
                 //FlowLayout b = new FlowLayout(FlowLayout.RIGHT);
                /* FlowLayout b = new FlowLayout(FlowLayout.RIGHT,10,10);
                 setLayout(b);
                 Button b1 = new Button("A");
                 Button b2 = new Button("B");
                 Button b3 = new Button("C");
                 Button b4 = new Button("D");
                 Button b5 = new Button("E");
                 add(b1);add(b2);add(b3);add(b4);add(b5);*/
 
                //GridLayout b = new GridLayout();
                 //GridLayout b = new GridLayout(3,3);
                 /*GridLayout b = new GridLayout(3,3,10,10);
                 setLayout(b);
                 Button b1 = new Button("1");
                 Button b2 = new Button("2");
                 Button b3 = new Button("3");
                 Button b4 = new Button("4");
                 Button b5 = new Button("5");
                 Button b6 = new Button("6");
                 Button b7 = new Button("7");
                 Button b8 = new Button("8");
                 Button b9 = new Button("9");
                 add(b1);add(b2);add(b3);add(b4);add(b5);add(b6);add(b7);add(b8);add(b9);*/


                 /*GridBagLayout b = new GridBagLayout();
                 setLayout(b);
                 Button b1 = new Button("1");
                 Button b2 = new Button("2");
                 Button b3 = new Button("3");
                 Button b4 = new Button("4");*/
                /* Button b5 = new Button("5");
                 Button b6 = new Button("6");
                 Button b7 = new Button("7");
                 Button b8 = new Button("8");
                 Button b9 = new Button("9");*/
                 //add(b1);add(b2);add(b3);add(b4);//add(b5);add(b6);add(b7);add(b8);add(b9);
 
                 CardLayout b = new CardLayout();
                 setLayout(b);
                 Button b1 = new Button("1");
                 Button b2 = new Button("2");
                 Button b3 = new Button("3");
                 Button b4 = new Button("4");
                 add(b1);add(b2);add(b3);add(b4);

                 addWindowListener(new WindowAdapter(){
                            public void windowClosing(WindowEvent we)
                            {
                                   System.exit(0);

                            }

                      });
                
        }
}
class EBorderLayout
{
         public static void main(String args[])
         {
              BL obj = new BL();
         }
}