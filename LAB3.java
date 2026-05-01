import java.lang.*;
import java.util.Scanner;
class Capitalize
{
         void capitalizedString(String str)
         {
                   char[] ch = new char[str.length()];
                   for(int i = 0 ; i < str.length() ; i++)
                   {
                              ch[i] = str.charAt(i);
                   }
                   for(int i = 0 ; i < ch.length ; i++)
                   {
                              if(i==0 && Character.isLowerCase(ch[i]))
                              {
                                   ch[i] = (char)(ch[i]-32);
                              }
                              if(ch[i] == ' ' && Character.isLowerCase(ch[i+1]))
                              {
                                   ch[i+1] = (char)(ch[i+1]-32);
                              }
                             //System.out.println((char)(ch[i]-32));
                   }
                   String modstr = new String(ch);
                   System.out.println(modstr);
         }
         void substring(String str,String sub)
         {
                   int f = 0,j = 0;
                   for(int i = 0 ; i < (str.length()-sub.length()) ; i++)
                   {
                              for(j = 0 ; j < sub.length() ; j++)
                              {
                                    if(str.charAt(i+j) != sub.charAt(j))
                                    {break;}
                              }
                              if(j >= sub.length())
                              {
                                    System.out.println(sub+"is found");
                                    f = 1;
                                    break;
                              } 
                   }
                   if(f!=1)
                   {
                          
                               System.out.println(sub+" is not found");
                   }
         }
}
class LAB3
{
          public static void main(String args[])
          {
                  Capitalize c = new Capitalize();
                  Scanner s = new Scanner(System.in);
                  System.out.println("Enter a sentence:");
                  String str = s.nextLine();
                  c.capitalizedString(str);
                  System.out.println("Enter a string:");
                  String ms = s.nextLine();
                  System.out.println("Enter a substring:");
                  String sub = s.nextLine();
                  c.substring(ms,sub);
          }
}