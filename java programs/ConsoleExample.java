import java.io.Console;
public class ConsoleExample 
{
    	public static void main(String[] args) 
	{
        	Console con = System.console();
        	if (con != null) 
		{
			String name = con.readLine("Enter your name: ");
			int age = Integer.parseInt(con.readLine("Enter your age: "));
			double salary = Double.parseDouble(con.readLine("Enter your salary: "));
char[] password = con.readPassword("Enter your password: ");
			System.out.println("Name      : " + name);
        		System.out.println("Age       : " + age);
        		System.out.println("Salary    : " + salary);
			System.out.println("Password Length : " + password.length);
        } 
	else {
            	System.out.println("Console is not available.");
        }
    }
}
