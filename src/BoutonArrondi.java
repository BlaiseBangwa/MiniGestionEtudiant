import javax.swing.*;
import java.awt.*;

public class BoutonArrondi extends JButton {
    int raduis;

    public BoutonArrondi(String text, int raduis) {
        super(text);
        this.raduis = raduis;
        setBorderPainted(false);
        setFocusPainted(false);
        setContentAreaFilled(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(getModel().isArmed() ? Color.GRAY : getBackground());
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), raduis, raduis);
        super.paintComponent(g2d);
        g2d.dispose();

    }

    @Override
    protected void paintBorder(Graphics g) {
        super.paintBorder(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(Color.white);
        g2d.drawRoundRect(0, 0, getWidth(), getHeight(), raduis, raduis);
        g2d.dispose();
    }
}
