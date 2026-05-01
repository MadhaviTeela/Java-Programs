import java.io.File;
import java.lang.*;
class HandlingFile
{ 
         public static void main(String args[])
         {
                   try
                   {
 
                         //File f = new File("abc.txt");
                        /* File f = new File("c:/java_programs/rguktn","xyz.txt");
                         System.out.println(f.exists());
                         System.out.println(f.createNewFile());
                         System.out.println(f.exists());
                         System.out.println(f.createNewFile());
                         File f = new File("mad");
                         f.mkdir();
                         System.out.println("directory created");
                        File f = new File("madha");
                        f.mkdir();
                        File f1 = new File(f,"cse.txt");
                        System.out.println("directory created");
                        f1.createNewFile();
                        File f = new File("abc.txt");
                        f.createNewFile();
                        
                           System.out.println("Size:"+f.length());
                           System.out.println("Isfile or not:"+f.isFile());
                          // System.out.println("Size:"+f.delete());
                           System.out.println("Size:"+f.getName());
                           System.out.println("Size:"+f.getAbsolutePath());*/
                     
                        File f = new File("c:/java_programs/rguktn");
                        String[] s = f.list();
                       System.out.println("The list of files are:");
                       for(int i = 0;i<s.length;i++)
                       {
                                
                                System.out.println(s[i]);
                       }
                       int files = 0,directory = 0;
                       
                       for(int i = 0;i<s.length;i++)
                       {
                                File f1 = new File(f,s[i]);
                                if(f1.isFile())
                                {
                                      System.out.println(s[i]);
                                      files++;
                                }
                                else
                                {
                                      directory++;
                                }
                       }
                       
                        System.out.println("Total:"+s.length);
                        System.out.println("Files:"+files);
                        
                        System.out.println("Directories:"+directory);
                       
                        
                   }
                   catch(Exception e)
                   {
                           System.out.println("There is a problem");
                   }
         }
}