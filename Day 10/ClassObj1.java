import java.io.*;
import java.util.*;

class AirConditioner
{
    private String model;
    private int price;
    private int ton;
   
   public void getDetails()
   {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter model: ");
      model = sc.nextLine();
      System.out.print("Enter price: ");
      price = sc.nextInt();
      System.out.print("Enter ton: ");
      ton = sc.nextInt();
   }
   public void displayDetails()
   {
      System.out.println("Model: " + model + " Price: " + price + " Ton: " + ton);
   }
}

class ClassObj1
{
   public static void main(String[] args)
   {
       AirConditioner a1 = new AirConditioner(); //[Model: Haier, Price: 35000, Ton: 1]
       AirConditioner a2 = new AirConditioner(); //[Model: Carrier, Price: 45000, Ton: 2]

       a1.getDetails();
       a2.getDetails();
       a1.displayDetails();
       a2.displayDetails();
   }
}