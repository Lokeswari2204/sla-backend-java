import java.io.*;

class Employee
{
   public static String companyName = "TCS";
   public static int count;

   public int id;
   public String name;

   public Employee(int empid, String empname)
   {
       id = empid;
       name = empname;
   }

   public static void displayCompany()
   {
        System.out.println("Company Name: " + companyName);
   }

   public void displayEmp()
   {
      System.out.println("Employee ID: " + id);
      System.out.println("Employee Name: " + name);
   }

   public static void totalEmp()
   {
       count++;
   }

}


class staticEg3
{
   public static void main(String[] args)
   {
       Employee e1 = new Employee(1, "Alex");
       Employee e2 = new Employee(2, "Jack");

       Employee.displayCompany();
       
       System.out.println("Employee details: ");
       
       e1.displayEmp();
       e1.totalEmp();
       e2.displayEmp();
       e2.totalEmp();
       
       System.out.println("Total Employees: " + Employee.count);
       
   }
}