
import java.io.*;
import java.util.*;

class shoppingBudget
{
  public static void main(String[] args)
  {
     Scanner sc = new Scanner(System.in);
     int budget = 5000;
     int total = 0;

      while ( total < budget )
      {
          System.out.println("Enter the product name: ");
          String name = sc.next();
          System.out.println("Enter the price: ");
          int price = sc.nextInt();

          if ( (total + price) <= budget )
          {
             total += price;
             System.out.println("Product added successfully");
          }
          else
          { 
              System.out.println("Insufficient balance..");
              System.out.println("Your remaining budget is " + (budget - total) + "Rupees");
              break;
          }
       }
       System.out.println("Total shopping amount: " + total );
  }
}


















