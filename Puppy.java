class Busi
{ 
   
   static int age = 0;
   static void sam()
    {
      Busi e = new Busi();
      e.pupp();
      
      System.out.println("Static Method:"+age);
    }
   void pupp()
   {
   //sam();
  Busi.age = Busi.age+7;
  //sam();
  System.out.println("Age:"+Busi.age);
  // sam();
   }
}

class Puppy
{
    public static void main(String args[])
    {
    //Busi b = new Busi();
    //b.pupp();
    Busi.sam();
    }
}