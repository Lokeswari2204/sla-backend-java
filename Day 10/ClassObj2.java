import java.io.*;
import java.util.*;

class Cloth
{
   private String type;
   private String size;
   private int price;

   public void getDetails()
   {
     Scanner sc = new Scanner(System.in);  
     System.out.print("Enter type: ");
     type = sc.nextLine();
     System.out.print("Enter size: ");
     size = sc.nextLine();
     System.out.print("Enter price: ");
     price = sc.nextInt();
   }
   
   public void displayDetails()
   {
     System.out.println("Type: " + type + " Size: " + size + " Price: " + price );  
   }
}

class ClassObj2
{
    public static void main(String[] args)
    {
        Cloth c1 = new Cloth();  // [ Type: Shirt, Size: L, Price: 800]
        Cloth c2 = new Cloth();  // [ Type: Pant, Size: M, price: 900 ]
        c1.getDetails();
        c2.getDetails();
        c1.displayDetails();
        c2.displayDetails();
    }
}