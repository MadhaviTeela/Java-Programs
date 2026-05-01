public class FindAge
{
          public void decide(String s) throws NumberFormatException,InvalidAge
          {
                  int age = Integer.parseInt(s);
                  if(age < 19)
                  {
                         throw new InvalidAge("Please Enter valid age");
                  }
                  else
                  {
                        System.out.println("Ok , You entered valid data");
                  }

          }

}