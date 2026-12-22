import java.io.*;

class Student
{
   private int rollno;
   private String name;
   private int mark;

   public int getRollno()
   {
      return rollno;
   }

   public void setRollno(int rollno)
   {
       this.rollno = rollno;
   }

   public String getName()
   {
        return name;
   }

   public void setName(String name)
   {
       this.name = name;
   }

   public int getMark()
   {
      return mark;
   }

   public void setMark(int mark)
   {
      this.mark = mark;
   }
   
}

class getSetMethod2
{
   public static void main(String[] args)
   {

     Student s1 = new Student();
     s1.setRollno(101);
     s1.setName("Alice");
     s1.setMark(90);

     System.out.println("Roll Number: " + s1.getRollno());
     System.out.println("Name: " + s1.getName());
     System.out.println("Mark: " + s1.getMark());

     
      
   }
}