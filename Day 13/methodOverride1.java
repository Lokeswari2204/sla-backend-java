import java.io.*;


class myClass1
{
    
    public void findArea()   // virtual method
    {
        System.out.println("Finding area of a circle..");
        
    }

    public void findCircumference()
    {
        System.out.println("Finding circumference of a circle...");
    }
}


class myClass2 extends myClass1
{
    
    double pi = 3.14;
    float r;
    public myClass2(float radius)
    {
        r = radius;
    }
    public void findArea()   // method overriding
    {
       System.out.println("Area of a circle is: " + pi * r * r);
    }


    public void findCircumference()
    {
       System.out.println("Circumference of a circle is: " + 2 * pi * r);
    }
}


class methodOverride1
{
    public static void main (String[] args)
    {
    myClass1 obj = new myClass2(7);
    obj.findArea();
    obj.findCircumference();
    }
}