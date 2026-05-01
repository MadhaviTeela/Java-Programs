package rguktn.controller;
import rguktn.model.*;
import rguktn.service.Vehicle;
import rguktn.service.serviceImpl.*;
import java.lang.*;
import java.util.Scanner;
public class Details
{
          public static void main(String args[])
          {
                  Scanner sc = new Scanner(System.in);
                  Student s = new Student();
                  Employee e = new Employee();
                  Vehicle v1 = new Car();
                  Vehicle v2 = new Scooter();
                  

                  System.out.print("Enter Employee 1 name:");
                  String ename = sc.nextLine();
                  e.setEmpName(ename);

                  System.out.print("Enter Employee 1 id:");
                  int eid = sc.nextInt();
                  e.setEmpId(eid);

                  System.out.print("Enter Employee 1 basic salary:"); 
                  int bs = sc.nextInt();
                  e.setBasicSalary(bs);

                  System.out.print("Enter Employee 1 hra:");
                  int hra = sc.nextInt();
                  e.setHra(hra);

                  System.out.print("Enter Employee 1 da:");
                  int da = sc.nextInt();
                  e.setDa(da);

                  
                   
                  System.out.print("Enter no.of children for Employee 1:");
                  int num = sc.nextInt();
                  sc.nextLine();
                  for(int i = 0;i < num; i++)
                  {
                           System.out.println("Enter child "+(i+1)+" details");

                           System.out.print("Enter student name:");
                           String sname = sc.nextLine();
                           
                           s.setStudentName(sname);

                           System.out.print("Enter student id:");
                           int sid = sc.nextInt();
                           s.setStudentId(sid);
                           
                           System.out.print("Enter student subject 1 marks:");
                           int sms1 = sc.nextInt();
                           s.setStudentms1(sms1);
                           
                           System.out.print("Enter student subject 2 marks:");
                           int sms2 = sc.nextInt();
                           s.setStudentms2(sms2);
                           
                           System.out.print("Enter student subject 3 marks:");
                           int sms3 = sc.nextInt();
                           s.setStudentms3(sms3);
                  }
                  sc.nextLine();
                  System.out.print("Enter the type of vehicle you have(scooter/car):");
                  String  vehicle = sc.nextLine();
                  
                  vehicle = vehicle.toLowerCase();

                  
                  System.out.print("Enter the type of vehicle engine(petrol/diesel):");
                  String  engine = sc.nextLine();
                  engine = engine.toLowerCase();

            
                  //Details entered by the user
                  System.out.println("Employee 1 Details:");
                  System.out.println("Employee name:"+e.getEmpname());
                  System.out.println("Employee id:"+e.getEmpid());
                  System.out.println("Employee basic salary:"+e.getbasicsalary());
                  System.out.println("Employee hra:"+e.gethra());
                  System.out.println("Employee da:"+e.getda());
                  System.out.println("Employee Total Salary:"+e.getTotalSalary());
                  //Details of student 
                  System.out.println("Student 1 Details:");
                  System.out.println("Student name:"+s.getsname());
                  System.out.println("Student id:"+s.getsid());
                  System.out.println("Student sub 1 marks:"+s.getms1());
                  System.out.println("Student sub 2 marks:"+s.getms2());
                  System.out.println("Student sub 3 marks:"+s.getms3());
                  System.out.println("Total Marks:"+s.getTotalmarks());
                  System.out.println("Average Marks:"+s.getAvgmarks());
                  System.out.println("Student Remarks:");
                  s.remarks();
                  //Vehicle details
                  if(vehicle.equals("car"))
                  {
                         v1.VehicleType();
                         v1.EngineType();
                  }
                  else if(vehicle.equals("scooter"))
                  {
                         v2.VehicleType();
                         v2.EngineType();
                  }
                  else{
                      System.out.println("Vehicle is"+vehicle);
                      System.out.println("Engine is"+engine);
                  }
          }
}