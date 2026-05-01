class InvalidAge extends Exception
{
           public InvalidAge(String s)
           {
                
           }
}
class Application 
{
          public static void main(String args[])
          {
                   try
                   {
                         String age = a[0];
                         
                   }
          }
}
class Validate
{
          void validate(String age)
          {
                    int age = Integer.parseInt(age);
                    if(age < 19)
                    {
                             throw new InvalidAge("Age should not be less than 19");
                    }
          }
}