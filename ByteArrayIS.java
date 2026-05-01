import java.io.*;
class ByteArrayIS
{
          public static void main(String args[]) throws Exception
          {
                 byte[] arr  = {1,2,3,4,5,6,7,8,9,10};
                 /*ByteArrayInputStream b = new ByteArrayInputStream(arr);
                 for(int i = 0; i < arr.length ; i++)
                 {
                      int data= b.read();
                      b.skip(2);
                      if(data==-1){break;} 
                      System.out.println(data);
                 }*/
                 FileOutputStream fos1 = new FileOutputStream("f1.txt");	
                 
                 FileOutputStream fos2 = new FileOutputStream("f2.txt");		
                 
                 FileOutputStream fos3 = new FileOutputStream("f3.txt");
              	 ByteArrayOutputStream bo = new ByteArrayOutputStream();
                 bo.write(arr);
                 //bo.write(100);
                 bo.writeTo(fos1);		
                 
                 bo.writeTo(fos2);		
                 
                 bo.writeTo(fos3);
                 bo.flush();		
          }
}