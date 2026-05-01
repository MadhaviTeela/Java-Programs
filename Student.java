package rguktn.model;
import java.lang.*;
import java.util.Scanner;

public class Student
{
         private int sid;
         private String sname;
         private int ms1;
         private int ms2;
         private int ms3;
         public void setStudentName(String sname)
         {
                 this.sname = sname;
         }
         public void setStudentId(int sid)
         { 
                 this.sid = sid;
         }
         public void setStudentms1(int ms1)
         {
                 this.ms1 = ms1;
         }
         public void setStudentms2(int ms2)
         { 
                 this.ms2 = ms2;
         }
         
         public void setStudentms3(int ms3)
         { 
                 this.ms3 = ms3;
         }
         public int getTotalmarks()
         {
                 return ms1+ms2+ms3;
         }
         public int getAvgmarks()
         { 
                 return (ms1+ms2+ms3)/3;
         }
         public void remarks()
         {
                 if(ms1>=35 && ms2>=35 && ms3>=35)
                 {
                         System.out.println("The student is pass");
                 }
                 else
                 {
                         System.out.println("The student is fail");
                 }
         }
         
         public String getsname()
         {
                 return sname;
         }
         public int getsid()
         {
                 return sid;
         }
         
         public int getms1()
         {
                 return ms1;
         }
         public int getms2()
         {
                 return ms2;
         }
         
         public int getms3()
         {
                 return ms3;
         }
        
}