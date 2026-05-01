public class StaticDemo
{
  private static int method = 0;
  static
  {
   method = 0;
   System.out.println("Class is loaded...and I'm executed!");
  }
  public static int count()
  {
   return ++method;
  }
  public static void main(String args[])
  {
    method++;
    System.out.println("count method calling:"+count());
    StaticDemo x = new StaticDemo();
    StaticDemo y = new StaticDemo();
    System.out.println("x = "+x.count());
    System.out.println("y = "+y.count());


  }
}