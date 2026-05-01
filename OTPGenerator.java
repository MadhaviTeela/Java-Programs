import java.util.*;
class otp
{
         Random r = new Random();
         String numberOtp()
         {
                  StringBuilder otp = new StringBuilder();
                  for(int i = 0; i < 6; i++)
                  {
                        otp.append(r.nextInt(9));
                  }
                  return otp.toString();
         }
         String charOtp()
         {
                  String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
                  StringBuilder otp = new StringBuilder();
                  for(int i = 0; i < 6; i++)
                  {
                        int index = r.nextInt(chars.length());
                        otp.append(chars.charAt(index));
                  }
                  return otp.toString();
         }
        String mixedOtp()
         {
                  String chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
                  StringBuilder otp = new StringBuilder();
                  for(int i = 0; i < 6; i++)
                  {
                        int index = r.nextInt(chars.length());
                        otp.append(chars.charAt(index));
                  }
                  return otp.toString();
         }
            
}
class OTPGenerator
{
            public static void main(String args[])
            {
                    otp o = new otp();
                    System.out.println("Number otp:"+o.numberOtp());
                    System.out.println("Character otp:"+o.charOtp());
                    System.out.println("Mixed otp:"+o.mixedOtp());
            }
}