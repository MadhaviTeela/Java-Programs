import java.awt.*;
class Mad extends Frame
{
            Mad()
            {
                     setTitle("Frame");
                     setBackground(Color.green);
                     setSize(500,500);
                     setVisible(true);
            }
            public void paint(Graphics g)
            {
                   Font f = new Font("ARIAL",Font.BOLD+Font.ITALIC,35);
                   g.setFont(f);
                   setForeground(Color.red);
                   g.drawString("Java",100,100);
            }
}
class Madframe
{
        /* public static void main(String args[])
         {
                     Frame f = new Frame("Frame1");
                     f.setTitle("Framewsz");
                     f.setBackground(Color.green);
                     f.setSize(500,500);
                     f.setVisible(true);

         }*/
         public static void main(String args[])              
         {
                  Mad m = new Mad();
         }
}