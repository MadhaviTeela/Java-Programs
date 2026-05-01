import java.io.*;
class FilesEx
{
            public static void main(String args[]) throws IOException
            {
                   File dir1 = new File("c:/java_programs/lab5_1");
                   dir1.mkdir();
                   File f1 = new File(dir1,"a.txt");

                   FileWriter fw1 = new FileWriter(f1);
                   String s = "Java is the most widely used language";
                   fw1.write(s);
                   fw1.flush();
                   System.out.println("written successfully");

                   File dir2 = new File("c:/java_programs/lab5_2");
                   dir2.mkdir();
                   File f2 = new File(dir2,"b.txt");

                   

                   FileReader fr = new FileReader("c:/java_programs/lab5_1/a.txt");
                   BufferedReader br =  new BufferedReader(fr);
                  
                   FileWriter fw = new FileWriter("c:/java_programs/lab5_2/b.txt");
                   BufferedWriter bw = new BufferedWriter(fw);

                   String line = br.readLine();
                 
                   while(line!=null)
                   {
                          bw.write(line);
                          line = br.readLine();
                           
                   }
                
                
                   
                   bw.flush();
                   br.close();
                   bw.close();
                   
                   
            }
}