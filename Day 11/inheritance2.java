import java.io.*;

class myclass1
{
    public int x,y,z;
    public void initialize()
    {
       x=10;
       y=5;
    }
    public void mul()
    {
       z = x * y;
       System.out.println("Multiplication: " + z);
    }
}

class myclass2 extends myclass1
{
    public void div()
    {
       z = x / y;
       System.out.println("Division: " + z);
    }
}

class myclass3 extends myclass2
{
   public void mod()
    {
       z = x % y;
       System.out.println("Modulous: " + z);
    }
}

class inheritance2    // multi level
{

    public static void main(String[] args)
    {
        myclass3 m3 = new myclass3();
        m3.initialize();
        m3.mul();
        m3.div();
        m3.mod();
    }
}
