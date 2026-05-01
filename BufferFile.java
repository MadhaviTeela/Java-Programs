import java.io.*;
public class BufferFile
{
         public static void main(String args[]) throws Exception
         {
                  /*FileReader fr = new FileReader("abc.txt");
                  BufferedReader br = new BufferedReader(fr);
                  int i = 0;*/
                  /*while((i=br.read())!=-1)
                  {
                          System.out.print((char)i);
                  }*/
                  /*String line = br.readLine();
                  while(line!=null)
                  {
                         System.out.println(line);
                         line = br.readLine();

                  }*/
                 /* FileWriter fw = new FileWriter("abc.txt");
                  BufferedWriter bw = new BufferedWriter(fw);
                  bw.write(100);
                  bw.newLine();
                  bw.write("Cse welcomes \n you");
                  char[] ch = {'r','g','u','k','t'};
                  bw.write(ch);  
                  bw.flush();*/
                 FileWriter fw = new FileWriter("abc.txt",false );
                 PrintWriter pw = new PrintWriter(fw);
                 /*pw.write(100);
                 pw.write('\n');
                 pw.println("cse");
                 pw.print(100);*/
                 pw.write("hello");
                 pw.flush();
                 System.out.println("Successfully completed");
         }
}