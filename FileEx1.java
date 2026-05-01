import java.io.*;
public class FileEx1
{
           public static void main(String args[]) throws Exception
           {
                      String f = args[0];
                      FileInputStream fis = new FileInputStream(f);
                      byte[] b = new byte[fis.available()];
                      fis.read(b);
                      
                      for(int i = 0;i<b.length;i++)
                      {
                               System.out.println(b[i]);
                      }
                     // System.out.println(b);
                      /*String s = new String(b);
                      System.out.println("copying...");
                      FileOutputStream fos = new FileOutputStream("mad.txt");
                      byte[] j = s.getBytes();
                      fos.write(j);
                      System.out.println("successfully copied");
                      fis.close();
                      fos.close();*/
                     // Image copying

                      /*FileInputStream fis = new FileInputStream("canva.jpeg");
                      byte[] b = new byte[fis.available()];
                      fis.read(b);
                      System.out.println("copying...");
                      FileOutputStream fos = new FileOutputStream("img.jpeg");
                      
                      fos.write(b);
                      System.out.println("successfully copied");
                      fis.close();
                      fos.close();*/


                      //counting occurence
                     /* FileInputStream fis = new FileInputStream("mad.txt");
                      byte[] b = new byte[fis.available()];
                      fis.read(b);
                      String s = new String(b);
                      String[] arr = s.split(" ");
                      int wordcount = arr.length;
                      System.out.println("Total no.of words :"+wordcount);
                      for(int i = 0;i<arr.length;i++)
                      {
                               System.out.println(arr[i]);
                      }
                      int cv = 0;
                      for(int i = 0;i<s.length();i++)
                      {
                            char ch = s.charAt(i);
                            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                            {
                                    cv++;
                            }
                      }
                      int st=0;
                      System.out.println("Total no.of vowels :"+cv);
                     for(int i = 0;i < arr.length; i++)
                     {
                              String val = arr[i];
                              if(val.equals("Software"))
                              {
                                     st++;
                              }
                     }
                      
                      System.out.println("Total no.of softwares :"+st);*/
                      
           }
}