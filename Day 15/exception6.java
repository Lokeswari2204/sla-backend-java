import java.io.*;
import java.util.*;


class UserException extends Exception
{
    public UserException(String message)
    {
       super(message);
    }
}


class exception6
{
    public static void main(String[] args)
    {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter your salary: ");  
         int salary = sc.nextInt();
         
         try 
         {
            if (salary > 0 )
            {
               System.out.println("Your salary is " + salary);
            }
            else
            {
               UserException u1 = new UserException("Error - Please enter a valid salary");
               throw u1;
            }
         }
         catch(UserException e)
         {
            System.out.println(e.getMessage());
         }
    }
}