import java.io.*;
class DataISDataOS
{
          public static void main(String args[]) throws Exception
          {
                 FileOutputStream fos = new FileOutputStream("f1.txt");
                 DataOutputStream dos = new DataOutputStream(fos);
                 dos.writeUTF("Madhavi TEELA");
                 dos.writeInt(68);
                 dos.writeBoolean(true);
                 
                 FileInputStream fis = new FileInputStream("f1.txt");
                 DataInputStream dis = new DataInputStream(fis);
                 String s =  dis.readUTF();
                 int n = dis.readInt();
                 Boolean b = dis.readBoolean();
                 
                 System.out.println(s);
                 System.out.println(n);
                 System.out.println(b);
                 
                // fos.write(100);
                // fos.write('A');
          }
}