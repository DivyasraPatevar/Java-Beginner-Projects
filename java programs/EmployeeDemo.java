import java.util.Scanner;

class Emp
{
    int eno;
    String name;
    float fee;

    // Input Method
    void input()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Number: ");
        eno = sc.nextInt();

        sc.nextLine();   // Consume newline

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Employee Fee: ");
        fee = sc.nextFloat();

    }

    // Output Method
    void output()
    {
        System.out.println("\nEmployee Details");
        System.out.println("--------------------");
        System.out.println("Employee Number : " + eno);
        System.out.println("Employee Name   : " + name);
        System.out.println("Employee Fee    : " + fee);
    }
}

public class EmployeeDemo
{
    public static void main(String args[])
    {
        Emp e = new Emp();

        e.input();
        e.output();
    }
}