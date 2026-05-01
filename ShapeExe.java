interface Shape
{
       double getcalculateArea();
}
class Circle implements Shape
{
       private double radius;
       public Circle(double radius)
       {
               this.radius = radius;
       }
       public double getcalculateArea()
       {
              return 3.14*radius*radius;
       }
}
class Square implements Shape
{
       private double side;
       public Square(double side)
       {
               this.side = side;
       }
       public double getcalculateArea()
       {
              return side*side;
       }
}
class ShapeExe
{
        public static void main(String k[])
        {
                Shape s = new Circle(5);
                System.out.println(s.getcalculateArea());
                Shape s1 = new Square(5);
                System.out.println(s1.getcalculateArea());
   
        }
}