import java.io.*;
import java.util.*;

class armstrong
{
   public static void main(String[] args)
   {
      int start = 100;
      int end = 999;
      String s = "";
      for(int i = start; i<=end; i++)
      {
         int sum = 0;
         int temp = i;
         while (temp!=0)
         {
           int digits = temp % 10;
           int cube = digits * digits * digits;
           sum = sum + cube; 
           temp = temp / 10; 
         }
         if ( sum == i )
         {
            s = s + i + " ";
         }
      }
      System.out.println("Armstrong series between 100 to 999: " + s);
   }
}