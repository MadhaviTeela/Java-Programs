import java.lang.*;
import java.util.*;
class Fun
{
           boolean search(String ms,String ss)
           {
                   int i, j;
                   for(i = 0; i <= ms.length()-ss.length(); i++)
                   {
                           for(j = 0; j < ss.length(); j++)
                           {
                                  if(ss.charAt(j) != ms.charAt(i+j))
                                  {
                                        break;
                                  }
                           }
                           if(j == ss.length())
                           {
                                return true;
                           }
                   }
                   return false;
           } 
           void capital(String cp)
           {
                 char mod[] = new char[cp.length()];
                 for(int i = 0 ; i < cp.length() ; i++)
                 {
                        if(i == 0)
                        {
                              mod[i] = (char)((int)(cp.charAt(i))-32);
                        }
                        
                        if(cp.charAt(i) == ' ')
                        {
                              mod[i] = (char)((int)(cp.charAt(i+1))-32);;
                        }
                        else
                        {
                              mod[i] = (char)((int)(cp.charAt(i)));;
                        }

                 }
                 for(int i = 0 ; i < mod.length ; i++)
                 {
                         System.out.print(mod[i]);
                 }
                 
           }
           
}

class Work
{
           public static void main(String args[])
           {
                     Scanner s = new Scanner(System.in);
                     Fun obj = new Fun();
                     String word,sub;
                     System.out.print("Enter a string:");
                     word = s.nextLine();
                    // word = word.toUpperCase();
                     //System.out.println("Modified string:"+" "+word.to);
                     //System.out.println("string:"+" "+word .toUpperCase());
                     //System.out.println("Modified string:"+" "+word);
                     obj.capital(word);
                     /*System.out.print("Enter a substring:");
                     sub = s.nextLine();
                     boolean r = obj.search(word,sub);
                     if(r)
                     {
                             System.out.println("sub string"+" "+sub+" "+"is found in"+" "+word);
                     }  
                     else
                     {
                             System.out.println("sub string"+" "+sub+" "+"is not found in"+" "+word);
                     } */                               
           }
}