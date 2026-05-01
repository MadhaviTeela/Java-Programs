package rguktn.model;
import java.lang.*;
import java.util.Scanner;

public class Employee
{
         private int Empid;
         private String Empname;
         private int basicsalary;
         private int hra;
         private int da;
         private int totalsalary;
         public void setEmpId(int Empid)
         {
                 this.Empid = Empid;
         }
         public void setEmpName(String Empname)
         { 
                 this.Empname = Empname;
         }
         public void setBasicSalary(int basicsalary)
         { 
                 this.basicsalary = basicsalary;
         }
         public void setHra(int hra)
         { 
                 this.hra = hra;
         }
         public void  setDa(int da)
         { 
                  this.da = da;
         }
         public int getTotalSalary()
         { 
                  totalsalary = basicsalary+hra+da;
                  return totalsalary;
         }
         public String getEmpname()
         {
                 return Empname;
         }
         public int getEmpid()
         {
                 return Empid;
         }
         
         public int getbasicsalary()
         {
                 return basicsalary;
         }
         public int gethra()
         {
                 return hra;
         }
         
         public int getda()
         {
                 return da;
         }
        
}