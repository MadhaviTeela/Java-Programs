import java.io.*;
public class Assignment1
{
             public static void main(String args[]) throws Exception
             {
                     FileOutputStream fos1 = new FileOutputStream("file1.txt");
                     String s1 = "JAVA\nPython\nWeb Development\nArtificial Intelligence\nMachine Learning\n1\n2\n3\n4\n5";
                     byte[] b1 = s1.getBytes();
                     fos1.write(b1);
                     fos1.flush();
                     fos1.close();
                     
                     FileOutputStream fos2 = new FileOutputStream("file2.txt");
                     String s2 = " ->A versatile and widely-used programming language\n ->A popular and beginner-friendly programming language\n ->The process of creating and maintaining websites and web applications\n ->The field of computer science that aims to create intelligent machines\n ->A subset of artificial intelligence that focuses on the development of algorithms and models";
                     byte[] b2 = s2.getBytes();
                     fos2.write(b2);
                     fos2.flush();
                     fos2.close();
      
                     FileReader fr1 = new FileReader("file1.txt");
                     BufferedReader br1 = new BufferedReader(fr1);
                     FileReader fr2 = new FileReader("file2.txt");
                     BufferedReader br2 = new BufferedReader(fr2);
                     PrintWriter fw = new PrintWriter("file3.txt");
                    // BufferedWriter bw = new BufferedWriter(fw);
                     String line1 = br1.readLine();
                     String line2 = br2.readLine();
                     while(line1!=null && line2!=null)
                     {
                           fw.println(line1);
                           fw.println(line2);
                           line1 = br1.readLine();
                           line2 = br2.readLine();
                     }
                     if(line1==null)
                     {
                           while(line2!=null)
                           {
                                    fw.println(line2);
                                    line2 = br2.readLine();
                                    
                           }
                     }
                     else
                     {
                           while(line1!=null)
                           {
                                    fw.println(line1);
                                    line1 = br1.readLine();
                                   
                           }
                     }
                     br1.close();
                     br2.close();
                     fw.flush();
                     fw.close();
             }
}