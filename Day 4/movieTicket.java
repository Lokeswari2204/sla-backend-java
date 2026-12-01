import java.io.*;
import java.util.*;

class movieTicket 
{
  public static void main(String[] args)
  {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the age: ");
      int age = sc.nextInt();
      int basePrice = 200;
      double discount;
      double price;
      if ( age < 5)
      {
         System.out.println("Price Free");
      } 
      else if (age >= 5 && age <= 12)
      {
        discount = 0.50 * basePrice;
        price = basePrice - discount;
        System.out.println("Discount: Rs. "+ discount);
        System.out.println("Payable price: Rs. "+ price);
      }
      else if (age >= 13 && age <= 17)
      {
        discount = 0.25 * basePrice;
        price = basePrice - discount;
        System.out.println("Discount: Rs. "+ discount);
        System.out.println("Payable price: Rs. "+ price);
      }
      else if (age >= 18 && age <= 59)
      {
        System.out.println("No discount");
        System.out.println("Payable price: Rs. "+ basePrice);
      }
      else 
      {
        discount = 0.40 * basePrice;
        price = basePrice - discount;
        System.out.println("Discount: Rs. "+ discount);
        System.out.println("Payable price: Rs. "+ price);
      }     
      
  }
}


