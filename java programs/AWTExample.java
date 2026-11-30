import java.awt.*;
public class AWTExample
{
    public static void main(String args[])
    {
        Frame f = new Frame("AWT Example");

        Label l = new Label("Welcome to AWT");
        l.setBounds(100, 50, 150, 30);
        Button b = new Button("Click Me");
        b.setBounds(100, 100, 100, 30);
        f.add(l);
        f.add(b);
        f.setSize(400, 250);
        f.setLayout(null);
        f.setVisible(true);
    }
}
