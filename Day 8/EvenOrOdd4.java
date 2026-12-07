import java.io.*;

class sample
{
   // no parameter, with return type
   public String evenOdd()
   {
      int a = 10;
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


class EvenOrOdd4
{
   public static void main(String[] args)
   {
       sample s1 = new sample();
       String result = s1.evenOdd();
       System.out.println("Result is: " + result);
   }
}