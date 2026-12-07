import java.io.*;

class sample
{
   // with parameter, with return type
   public String evenOdd(int a)
   {
      if(a % 2 == 0)
      {
         return "Even Number";
      }
      else
      {
        return "Odd Number";
      }
   }
}


class EvenOrOdd3
{
   public static void main(String[] args)
   {
       sample s1 = new sample();
       int a = 11;
       String result = s1.evenOdd(a);
       System.out.println("Result is: " + result);
   }
}