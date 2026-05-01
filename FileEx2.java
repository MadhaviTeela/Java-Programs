import java.io.*;
class FileEx2 
{
          public static void main(String args[]) throws IOException
          {    File f = new File("count.txt");
             FileWriter fw = new FileWriter(f);
             BufferedWriter bw = new BufferedWriter(fw);
             String[] arr = {" !H3ll0 w0rld! Th1s is an ex@mpl3 p@r@graph\nw1th sp3ci@l ch@r@ct3rs\nnumb3rs and alph@b3ts.It includ3s",
                         " @ sym$ol$ such as @ ! 3 and $. The m1xtur3\nof special char@ct3rs numb3rs and alph@b3ts makes it\nun1qu3 and d1vers3.",
                         "Th1s par@graph showcases the v@riety of\nch@r@ct3rs that can be included"};
             
             for(String par:arr)
             {
                     bw.write(par);
                     bw.newLine();
             }
             bw.flush();
            
             FileReader fr = new FileReader(f);
             BufferedReader br = new BufferedReader(fr);
             int i,cl = 0,cd = 0,ca = 0,cv = 0,cs = 0, clines = 0,cp = 0,cw = 0;
             String line;
             StringBuffer array = new StringBuffer();
            while((line=br.readLine())!=null)
            {
                    clines+=1;
                    array.append(line);
                    if(line.trim()!=line)
                    {cp+=1;}
        
            }
            
         
             String par = new String(array);
             String[] words = par.split(" ");
             
             
             cw = words.length;
            
             for(i = 0 ; i < par.length() ; i++)
             {
                    char j = par.charAt(i);
                    cl+=1;
                    if(Character.isDigit(j))
                    {
                          cd+=1;
                    }
                    if(Character.isLetter(j))
                    {
                          ca+=1;
                    } 
                    
                     if(j == 'a' || j == 'e' || j == 'i' || j == 'o' || j == 'u'|| j == 'A' || j == 'E' || j == 'I' || j == 'O' || j == 'U')
                     {
                                    cv++;
                     }
                    if(!Character.isLetterOrDigit(j))
                    {
                          cs+=1;
                    }
                   
             }
          
            
            System.out.println("No.of Words:"+cw);
            System.out.println("No.of Letters:"+cl);
            System.out.println("No.of Digits:"+cd);
            System.out.println("No.of Alphabets:"+ca);
            System.out.println("No.of Vowels:"+cv);
            System.out.println("No.of Symbols:"+cs);
            System.out.println("No.of Lines:"+clines);
            System.out.println("No.of paragraphs:"+cp);
             
          }
}