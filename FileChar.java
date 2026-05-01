import java.io.*;
public class FileChar
{
         public static void main(String args[]) throws Exception
         {
                   /*FileReader fr = new FileReader("Even.java");
                   int i = fr.read();
                   while(i!=-1)
                   {
                          System.out.print((char)i);
                          i = fr.read();
                   }*/
                  /* File f1 = new File("Even.java");
                   FileReader fr = new FileReader(f1);
                   int i = fr.read();
                   while(i!=-1)
                   {
                          System.out.print((char)i);
                          i = fr.read();
                   }*/
                  /* File f1 = new File("Even.java");
                   FileReader fr = new FileReader(f1);
                   char[] ch = new char[(int)f1.length()];
                   fr.read(ch);
                   for(int i = 0; i<ch.length;i++)
                   {
                           System.out.print((char)ch[i]);
                   }*/
                  /* File f = new File("abc.txt");
                   FileWriter fw = new FileWriter(f);
                   char[] ch = {'h','e','i'};
                   String s = "cse";
                    fw.write(s);*/
                   //fw.write(ch,0,2);
                   //fw.write("and Java is the best");
                  // fw.flush();
                 File f = new File("abc.txt");
                 f.createNewFile();
                 FileWriter fw = new FileWriter(f);
                 fw.write("Example of File Writer and Reader");
                 fw.flush();
                 System.out.println("Successfully written");
                 FileReader fr = new FileReader(f);
                 char[] ch = new char[(int)f.length()];
                 fr.read(ch);
                 for(int i = 0; i<ch.length; i++)
                 {
                        System.out.print(ch[i]);
                 }
                 fw.close();

         }
}