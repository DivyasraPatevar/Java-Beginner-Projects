import javax.swing.*;
public class SwingDemo
{
    public static void main(String[] args)
    {
        JFrame f = new JFrame("My First Swing Application");
        JLabel l = new JLabel("Welcome to Swing");
        JButton b = new JButton("Click Me");

        l.setBounds(100, 50, 200, 30);
        b.setBounds(100, 100, 120, 30);
        f.add(l);
        f.add(b);
        f.setSize(400, 250);
        f.setLayout(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
