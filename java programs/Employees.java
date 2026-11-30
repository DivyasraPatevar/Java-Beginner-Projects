import java.util.*;
class Employees
{
int empid;
String name;
double salary;
void getInput()
{
Scanner in =  new Scanner(System.in);
System.out.print("Enter empid : ");
empid=in.nextInt();
System.out.print("Enter name: ");
name=in.next();
System.out.println("Enter Salary: ");
salary=in.nextDouble();
}
void display()
{
System.out.println("Empid  is : " + empid);
System.out.println("Name : " + name);
System.out.println("Salary  is :" +salary);
}
public static void main(String args[])
{
Employees e = new Employees();
e.getInput();
e.display();
}
}

