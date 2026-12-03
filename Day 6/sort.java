import java.io.*;
import java.util.*;

class sort
{
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the length of the array: ");
       int n = sc.nextInt();
       int [] arr = new int[n];  
       for(int i =0; i<n; i++)
       {
          System.out.println("Enter element " + (i+1) + ":");   
          arr[i] = sc.nextInt();
       }
       for(int i =0; i<n; i++)
       {
          for(int j=0; j<i+1; j++)
          {
              if (arr[i] < arr[j])
              {
                  int temp = arr[i];
                  arr[i] = arr[j];
                  arr[j] = temp;
              }
          }
       }

       System.out.println("Sorted array: ");
       for(int i =0; i<n; i++)
       {
           System.out.println(arr[i]);
       }
     
    }
}