import java.io.*;

abstract class myclass1
{
    public abstract void findArea();
    public abstract void findCircumference();
}

class myclass2 extends myclass1
{
    int a ;
    public myclass2(int side)
    {
       a = side;
    }
    public void findArea()
    {
       System.out.println("Area of a square: " + a*a);
    }
    public void findCircumference()
    {
       System.out.println("Perimeter of a square: " + 4*a);
    }
}

class myclass3 extends myclass1
{
    int l, b ;
    public myclass3(int len, int bred)
    {
       l = len;
       b = bred;
    }
    public void findArea()
    {
       System.out.println("Area of a rectangle: " + l*b);
    }
    public void findCircumference()
    {
       System.out.println("Perimeter of a rectangle: " + 2 * (l + b));
    }
}
class abstractMethod
{
   public static void main(String[] args)
   {
     myclass1 obj1 = new myclass2(5);
     obj1.findArea();
     obj1.findCircumference();
     myclass1 obj2 = new myclass3(3,4);
     obj2.findArea();
     obj2.findCircumference();
   }
}
