import java.io.*;
import java.nio.charset.*;
public class InputSR
{
                 public static void main(String args[])
                 {
                       // char[] ch = new char[100];
                        String s = "welcome to the world of cse";
                        try
                        {
                               /* FileInputStream fis = new FileInputStream("abc.txt");
                                InputStreamReader isr = new InputStreamReader(fis,Charset.forname("UTF-8"));
                                isr.read(ch);
                                System.out.println("The data is:");
                                System.out.println(ch);
                                FileInputStream fis = new FileInputStream("abc.txt");
                                InputStreamReader isr1 = new InputStreamReader(fis);
                                InputStreamReader isr2 = new InputStreamReader(fis,Charset.forName("UTF-8"));
                                System.out.println("without encoding"+isr1.getEncoding());
                                System.out.println("with encoding"+isr2.getEncoding());*/

                                FileOutputStream fos = new FileOutputStream("abc.txt");
                                OutputStreamWriter osw = new OutputStreamWriter(fos);
                               osw.write(s);
                               osw.flush();
                               System.out.println("Completed"); 
                     
                        }
                        catch(Exception e)
                        {
                                System.out.println(e);
                        }
        
                 }
}