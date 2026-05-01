import java.io.*;
class OutputFile
{
        public static void main(String args[]) throws Exception
        {
                 /* FileOutputStream fos = new FileOutputStream("mad.txt");
                  fos.write('M');
                  System.out.println("successfully written");*/
                  File f = new File("mad.txt");
                  FileOutputStream fos = new FileOutputStream(f,true);
                  //fos.write('H');
                 String s = "and It has good number of job oppurtunities";
                 byte[] b = s.getBytes();
                 fos.write(b);
                 System.out.println("successfully written");
                 fos.close();
                  
        }
}