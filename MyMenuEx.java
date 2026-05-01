import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class MCE extends JFrame implements ActionListener
{
            JMenuBar mb;
            JMenu m1,m2,m3,m4;
            JMenuItem mi1,mi2,mi3,mi4,mi5,mi6,mi7,mi8,mi9;
            JCheckBoxMenuItem mc1,mc2,mc3;
            JLabel lb;
            MCE()
            {
                     setTitle("MenuBar");
                     setVisible(true);
                     setSize(400,300);
                     setBackground(Color.gray);
                     
                     mb = new JMenuBar();
                     setJMenuBar(mb);
                    
                     m1 = new JMenu("File");
                     m2 = new JMenu("Edit");
                     m3 = new JMenu("Window");
                     m4 = new JMenu("NewFlipBook");

                     mi1 = new JMenuItem("New");
                     mi2 = new JMenuItem("Save");
                     mi3 = new JMenuItem("Open");
                     mi4 = new JMenuItem("New Empty FB");
                     mi5 = new JMenuItem("New Img Sequence");
                     mi6 = new JMenuItem("Cut");
                     mi7 = new JMenuItem("Undo");
                     mi8 = new JMenuItem("Exit");
                     mi9 = new JMenuItem("Copy");


                     mc1 = new JCheckBoxMenuItem("Lagoon");
                     mc2 = new JCheckBoxMenuItem("Brush Palette");
                     mc3 = new JCheckBoxMenuItem("Brush Library");

                     mb.add(m1);
                     mb.add(m2);
                     mb.add(m3);
                     mb.add(m4);

                     m1.add(mi1);
                     m1.add(mi2);
                     m1.add(mi3);
                     m1.add(m4); //add new flip book to file menu
                     m4.add(mi4);
                     m4.add(mi5);
                     m1.add(mi8);
 
                     m2.add(mi7);
                     m2.add(mi9);
                     m2.add(mi6);
 
                     m3.add(mc1);
                     m3.add(mc2);
                     m3.add(mc3);
                     lb = new JLabel("clicked Display here",JLabel.CENTER);
                     add(lb);
                     mi1.addActionListener(this);
                     mi2.addActionListener(this);
                     mi3.addActionListener(this);
                     mi4.addActionListener(this);
                     mi5.addActionListener(this);
                     mi6.addActionListener(this);
                     mi7.addActionListener(this);
                     mi8.addActionListener(this);
                     mi9.addActionListener(this);
                     
                     addWindowListener(new WindowAdapter(){
                               public void windowClosing(WindowEvent we)
                               {
                                          System.exit(0);
                               }
                     });
            }
            public void actionPerformed(ActionEvent ae)
            {
                     if(ae.getActionCommand().equals("New"))
                     {
                             lb.setText("New Menu Item clicked");
                     }
                     else if(ae.getActionCommand().equals("Open"))
                     {
                             lb.setText("Open Menu Item clicked:");
                     }
                     else if(ae.getActionCommand().equals("Save"))
                     {
                             lb.setText("Save Menu Item clicked:");
                     }
                     else if(ae.getActionCommand().equals("New Empty FB"))
                     {
                             lb.setText("New Empty FB Menu Item clicked:");
                     }
                     else if(ae.getActionCommand().equals("New Img Sequence"))
                     {
                             lb.setText("New Img Sequence Menu Item clicked:");
                     }
                     else if(ae.getActionCommand().equals("Undo"))
                     {
                             lb.setText("Undo Menu Item clicked:");
                     }
                     else if(ae.getActionCommand().equals("Cut"))
                     {
                             lb.setText("Cut Menu Item clicked:");
                     }
                     else if(ae.getActionCommand().equals("Copy"))
                     {
                             lb.setText("Copy Menu Item clicked:");
                     }
                     else if(ae.getActionCommand().equals("Exit"))
                     {
                              System.exit(0);
                     }
                    
            }
}
class MyMenuEx
{
             public static void main(String args[])
             {
                      MCE mc = new MCE();
             }
}