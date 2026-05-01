import java.io.*;
public class Assignment2
{
          public static void main(String args[]) throws Exception
          {
                 FileOutputStream fos = new FileOutputStream("orfile1.txt");
                 String s = "112234556";
                 byte[] b = s.getBytes();
                 fos.write(b);
                // byte[] b = {1,1,2,2,3,4,5,5,6};
                // fos.write(b);
                 /*for(int i = 0; i < b.length ; i++)
                 {
                         fos.write(b[i]);
                 }*/
                 fos.flush();
                 //FileInputStream fis = new FileInputStream("orfile1.txt");

                 //File orfile1 reading
                 FileInputStream fis = new FileInputStream("orfile1.txt");
                 byte[] by = new byte[fis.available()];
                 fis.read(by);
                 int[] freq = new int[by.length];
                 for(int i = 0 ; i < by.length ; i++)
                 {
                        int count = 1;
                        if(freq[i]!=-1)
                        {
                        
                                   for(int j = i+1 ; j < by.length ; j++)
                                   {
                                        if(by[i] == by[j])
                                        {   count++;
                                            freq[j] = -1;
                                        }
                                   }
                                   freq[i] = count;
                       }
                       
                 }
                 FileOutputStream fos1 = new FileOutputStream("dupfile.txt");
                 for(int i = 0 ;  i < by.length ; i++)
                 {
                          if(freq[i] > 1)
                          {
                               fos1.write(by[i]);
                          }
                 }
                 fos1.flush();
                 fos1.close();

                 byte[] notdup = new byte[by.length];
                 int j = 0;
                 for(int i = 0 ; i < by.length ; i++)
                 {
                       boolean found = false;
                       for(byte ele:notdup){
                             if(ele == by[i])
                             {
                                   found = true;
                                   break;
                             }
                          
                       }
                       if(!found)
                       { 
                            notdup[j] = by[i];
                            j++;
                       }
                 }
                FileOutputStream fos2 = new FileOutputStream("outputfile.txt");
                fos2.write(notdup);
                fos2.flush();
                fos2.close();
                fis.close();
                 
 
          }
}