class Square
   {
     static void square_num(float num)
       {
          float res = num*num;
          System.out.printf("The square is:"+res);
       }
}
class Main
  {
    public static void main(String args[])
     {
          float n;
          n = Float.parseFloat(args[0]);
          //Square obj = new Square();
          //obj.square_num(n);
          Square.square_num(n);

     }
  }