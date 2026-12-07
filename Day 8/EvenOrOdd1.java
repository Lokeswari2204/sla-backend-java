import java.io.*;

class sample
{
   // no parameter, no return type
   public void evenOdd()
   {
      int a = 8;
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


class EvenOrOdd1
{
   public static void main(String[] args)
   {
       sample s1 = new sample();
       s1.evenOdd();
       
   }
}