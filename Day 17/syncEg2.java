import java.io.*;

class Account
{
     public int balance = 5000;
     public synchronized void accessAccount(int amount)
     {
       try
       {
          if (balance >= amount )
          {
             System.out.println("Withdrawing " + amount); 
             balance = balance - amount;
             System.out.println("Remaining balance: " + balance);
             Thread.sleep(3000);
          }
          else
          {
             System.out.println("Insufficient balance");
             Thread.sleep(3000);
          }
       }
       catch(InterruptedException e)
       {
       }
       
     }
}


class Person1 extends Thread
{
      public Account acc;
      public void run()
      {
         acc.accessAccount(4000);
      }
}

class Person2 extends Thread
{
      public Account acc;
      public void run()
      {
         acc.accessAccount(3000);
      }
}


class syncEg2
{
     public static void main(String [] args)
     {
         Account obj = new Account();

         Person1 p1 = new Person1();
         Person2 p2 = new Person2();

         p1.acc = obj;
         p2.acc = obj;

         p1.start();
         p2.start();
       
     }
}