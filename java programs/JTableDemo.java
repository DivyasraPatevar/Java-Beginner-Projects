import javax.swing.*;

public class JTableDemo extends JFrame
{
    JTable table;

    JTableDemo()
    {
        String data[][] =
        {
            {"101", "Ravi", "85"},
            {"102", "Sita", "90"},
            {"103", "Rahul", "78"}
        };

        String columns[] =
        {
            "Roll No", "Name", "Marks"
        };

        table = new JTable(data, columns);

        JScrollPane sp = new JScrollPane(table);

        add(sp);

        setSize(400, 200);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String args[])
    {
        new JTableDemo();
    }
}