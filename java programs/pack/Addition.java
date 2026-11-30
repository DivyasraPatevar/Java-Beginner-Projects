package pack;

public class Addition 
{
    private double D1, D2;

    public Addition(double a, double b) 
{
        D1 = a;
        D2 = b;
    }

    public void sum() {
        System.out.println("Sum = " + (D1 + D2));
    }
}