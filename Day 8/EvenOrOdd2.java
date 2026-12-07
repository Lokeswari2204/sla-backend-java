import java.io.*;

class sample
{
   // with parameter, no return type
   public void evenOdd(int a)
   {
      if(a % 2 == 0)
      {
         System.out.println("Even number");
      }
      else
      {
        System.out.println("Odd number");
      }
   }
}


class EvenOrOdd2
{
   public static void main(String[] args)
   {
       sample s1 = new sample();
       int a = 10;
       s1.evenOdd(a);
       
   }
}