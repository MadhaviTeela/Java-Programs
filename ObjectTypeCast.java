class A
{
void m()
{

System.out.println("m method in class A");
}
void m1()
{
System.out.println("m1 method in class A");
}
}
class B extends A
{
void m()
{

System.out.println("m method in class B");
}
void m1()
{
System.out.println("m1 method in class B");
}
}
class ObjectTypeCast
{
public static void main(String args[])
{
A a=new A();
A a1=new A();
B b=new B();
a=a1; //object type casting
a.m1();
a=b; //implicit type casting
a.m1();
//b=a; //explicit and data loss
b=(B)a; //explicit to avoid data loss
b.m();
}
}