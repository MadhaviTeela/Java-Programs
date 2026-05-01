import java.awt.*;
import java.awt.event.*;
class MCE extends Frame
{
            MenuBar mb;
            Menu m1,m2,m3,m4;
            MenuItem mi1,mi2,mi3,mi4,mi5,mi6,mi7,mi8,mi9;
            CheckboxMenuItem mc1,mc2,mc3;
            MCE()
            {
                     setTitle("MenuBar");
                     setVisible(true);
                     setSize(400,300);
                     setBackground(Color.gray);
                     
                     mb = new MenuBar();
                     setMenuBar(mb);
                     m1 = new Menu();
                    /* m1 = new Menu("File");
                     m2 = new Menu("Edit");
                     m3 = new Menu("Window");
                     m4 = new Menu("NewFlipBook");

                     mi1 = new MenuItem("New");
                     mi2 = new MenuItem("Save");
                     mi3 = new MenuItem("Open");
                     mi4 = new MenuItem("New Empty FB");
                     mi5 = new MenuItem("New Img Sequence");
                     mi6 = new MenuItem("Cut");
                     mi7 = new MenuItem("Undo");
                     mi8 = new MenuItem("Exit");
                     mi9 = new MenuItem("Copy");


                     mc1 = new CheckboxMenuItem("Lagoon");
                     mc2 = new CheckboxMenuItem("Brush Palette");
                     mc3 = new CheckboxMenuItem("Brush Library");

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
                     m3.add(mc3);*/
                 

                     addWindowListener(new WindowAdapter(){
                               public void windowClosing(WindowEvent we)
                               {
                                          System.exit(0);
                               }
                     });
            }
}
class MyMenuEx
{
             public static void main(String args[])
             {
                      MCE mc = new MCE();
             }
}