import java.lang.*;
import java.util.*;

class Registration
{
 
       public static void main(String args[])
      {
         /*Scanner s = new Scanner(System.in);
         StringBuffer sb = new StringBuffer("livepyu");
         String st = "eaoy";
         String arr = new String();
         char otp[] = new char[4];
         char com[] = new char[8];
         sb.replace(1,4,st);
         System.out.println(sb); 
         Random r = new Random();
         System.out.println(r.nextFloat());
         System.out.println(r.nextDouble());
         System.out.println(r.nextLine());
         System.out.println();
         System.out.println("otp"+" "+r.nextInt(1000,10000));
         System.out.println(r.nextFloat(-10.0f,-1.0f));
          for(int i = 0 ; i<4 ; i++)
          {
                int j =  r.nextInt(65,91);
                arr.charAt(i) = Integer.toString(j);
                otp[i] = (char)j;
               
          }
          System.out.println("Alphabet otp:");
          for(int i = 0 ; i < 4 ; i++)
          {
                System.out.print(otp[i]);
          }
          for(int i = 0 ; i < 8 ; i = i+2)
          {
                  System.out.println(i);
                  int j = r.nextInt(97,123);
                  com[i] = (char)j;
                  com[i+1] = (char)(r.nextInt(48,58));
          }
          System.out.println();
          System.out.println("combo otp:");
          for(int i = 0 ; i < 8 ; i++)
          {
                System.out.print(com[i]);
          }*/
          StringTokenizer   t =  new StringTokenizer("Hello@World@ I Love @Coding","@");
          System.out.println(t);
          System.out.println(t.countTokens());
		int count=0;
	while(t.hasMoreTokens())
	{
		count++;
		System.out.println(t.nextToken());
		
	}
	System.out.println(count);
          /*System.out.println(t.hasMoreTokens());
          System.out.println(t.nextToken());*/
          /*Random r = new Random();
          char arr[] = new char[62];
          int j = 97,m = 65;
          int k = 48,n = arr.length-1;
          for(int i = 0 ; i < 26; i++)
          {
               arr[i] = (char)j;
               arr[n] = (char)m;
               m++;
               n--;
                j++;
                
          }
          for(int i = 26 ; i < 36; i++)
          {
               arr[i] = (char)k;
                k++;
                
          }
          
          for(int i = 0 ; i < 4 ; i++)
          {
                int a = r.nextInt(62);
                System.out.print(arr[a]);
          }*/
         /* for(int i = 0 ; i < arr.length ; i++)
          {
                //int a = r.nextInt(36);
                System.out.print(arr[i]);
          }*/
		String a=new String("akshilo vescse");
		String k="akshilo vescse";
		String b=new String("madhaviloveskoding");
		System.out.println(a.regionMatches(false,6,b,8,5));
		char c[]=new char[10];
		k.getChars(1,7,c,3);
		for(int i=0;i<c.length;i++)
		{
          		System.out.println(i+" "+c[i]);
		}
      }
}
