import javax.swing.*;
import java.awt.*;

public class PanelArrondi extends JPanel {
    int arrondi;

    public PanelArrondi(int Raduis) {
        arrondi = Raduis;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(getBackground());
        int width = getWidth();
        int height = getHeight();
        g2d.fillRoundRect(0, 0, width, height, arrondi, arrondi);
        g2d.dispose();

    }


}
