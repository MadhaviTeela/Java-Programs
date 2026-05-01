import java.io.*;
public class InputFile 
{
         public static void main(String args[]) throws Exception
         {
                     FileInputStream fis = new FileInputStream("abc.txt");
                     int i = fis.read();
             
                    // System.out.println("The readed data:"+(char)i);
                    /* int i = 0;
                    while((i=fis.read())!=-1){
                           System.out.print((char)i);
                    }*/
                    /*File f = new File("pqr.txt");
                    f.createNewFile();
                    FileInputStream fis = new FileInputStream(f);
                    int i = 0;
                    while((i=fis.read())!=-1){
                           System.out.print((char)i);
                    }*/
                    /*FileInputStream fis = new FileInputStream("abc.txt");
                     System.out.println(fis.available());
                    byte[] b = new byte[fis.available()];
                    fis.read(b);*/
                    /* System.out.println(fis.available());
                    fis.read(b);
                    System.out.println(fis.available());
                    for(int k = 0 ; k<b.length;k++)
                    {
                            System.out.print((char)b[k]);
                    }*/
                  /*String data = new String(b);
                  System.out.println(data);*/
                   
         }
}