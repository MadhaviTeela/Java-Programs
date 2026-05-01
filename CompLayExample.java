import java.awt.*;
import java.awt.event.*;
class CompButton extends Frame implements ActionListener
{
             Button b1,b2,b3,b4;
             Label lb;
             CompButton()
             {
                   
                 setTitle("Event Handling");
                 setVisible(true);
                 setSize(700,300);
                 setBackground(Color.gray);
                 BorderLayout b = new BorderLayout();
                 setLayout(b);
                 b1 = new Button("north");
                 b2 = new Button("south");
                 b3 = new Button("east");
                 b4 = new Button("west");
                 lb = new Label();
                 lb.setAlignment(Label.CENTER);
                 add(b1,BorderLayout.NORTH);
                 add(b2,BorderLayout.SOUTH);
                 add(b3,BorderLayout.EAST);
                 add(b4,BorderLayout.WEST);
                 add(lb);

                 b1.addActionListener(this); // Listener class object
                 b2.addActionListener(this);
                 b3.addActionListener(this);
                 b4.addActionListener(this);
                 addWindowListener(new WindowAdapter(){
                           public void WindowClosing(WindowEvent we)
                           {
                                 System.exit(0);
                           }
                 }
                 );
             }
             public void actionPerformed(ActionEvent ae)
             {
                      if(ae.getSource()==b1)
                      {
                            System.out.println("You have clicked:"+b1.getLabel());
                            //String s1 = b1.getLabel();
                            lb.setText("clicked on "+b1.getLabel()+" button");
                      }
                      if(ae.getSource()==b2)
                      {
                            System.out.println("You have clicked "+b2.getLabel());
                            lb.setText(b2.getLabel());
                      }
                      if(ae.getSource()==b3)
                      {
                            System.out.println("You have clicked:"+b3.getLabel());
                            lb.setText(b3.getLabel());
                            System.exit(0);
                      }
                      if(ae.getSource()==b4)
                      {
                            System.out.println("You have clicked:"+b4.getLabel());
                            lb.setText(b4.getLabel());
                      }
             }
            
}
class CompLayExample
{
           public static void main(String args[])
           {
                  new CompButton();
           }
              
}