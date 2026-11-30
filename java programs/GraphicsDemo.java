import java.applet.Applet;
import java.awt.*;

/*
<applet code="GraphicsDemo.class" width="500" height="300">
</applet>
*/
public class GraphicsDemo extends Applet
{
    public void paint(Graphics g)
    {
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.setColor(Color.BLUE);
        g.drawString("Java AWT Graphics Methods", 100, 40);
        g.setColor(Color.RED);
        g.drawLine(50, 60, 450, 60);
        g.setColor(Color.BLACK);
        g.drawRect(50, 80, 120, 70);
        g.setColor(Color.GREEN);
        g.fillRect(200, 80, 120, 70);
        g.setColor(Color.BLUE);
        g.drawOval(50, 180, 120, 70);
        g.setColor(Color.ORANGE);
        g.fillOval(200, 180, 120, 70);
        g.setColor(Color.MAGENTA);
        g.drawArc(350, 80, 100, 100, 0, 180);
        g.setColor(Color.CYAN);
        g.fillArc(350, 200, 100, 100, 0, 180);
    }
}