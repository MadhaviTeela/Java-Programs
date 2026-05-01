class University
{ 
         int a;
         static int b;
         static class Branch
         {
                 public static void main(String args[])
                 {
                      //this is inner class
                      System.out.println("Branch class");
                 }
                
         }
         public static void main(String args[])
         {
             //this is main method
             System.out.println("University class");
         }
}