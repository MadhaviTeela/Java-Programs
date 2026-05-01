import java.io.*;
public class Assignment1
{
             public static void main(String args[])
             {
                     FileOutputStream fos1 = new FileOutputStream("file1.txt");
                     String s = "apple\nball\ncat\ndog\nElephant";
                     byte[] b = s.getBytes();
                     fos1.write(b);
                     fos1.flush();
                     fos1.close();
             }
}