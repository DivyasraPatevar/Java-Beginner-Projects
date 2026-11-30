import java.applet.Applet;
import java.awt.Graphics;
/*
<applet code="RectangleArcDemo.class" width="500" height="400">
</applet>
*/
public class RectangleArcDemo extends Applet
{
    public void paint(Graphics g)
    {
        g.drawRect(100, 80, 200, 100);
        g.drawArc(150, 220, 200, 100, 0, 180);
    }
}