import javax.swing.*;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;

public class CustomButton extends JButton {
    private String text;
    private Image backgroundImage;
    private boolean isWinner = false;
    private boolean isWinner2 = false;



    public CustomButton(ImageIcon backgroundIcon) {
        // bahot el  background image
        backgroundImage = backgroundIcon.getImage();
        setOpaque(false);
    }

    public void setWinner(boolean winner) {
        isWinner = winner;
        repaint(); // Trigger repaint
    }
    public void setWinner2(boolean winner) {
        isWinner2 = winner;
        repaint(); // Trigger repaint
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image scaled to fit the button size
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }


        if (isWinner) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(new Color(139,0,0));
            g2d.setStroke(new BasicStroke(10)); // Set the stroke width to 5 pixels bakhly el line thicker

            int startY = getHeight() / 2;
            int endX = getWidth();

            g2d.drawLine(0, startY, endX, startY);
            g2d.dispose();
        }
        if (isWinner2) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(10)); // Set the stroke width to 5 pixels bakhly el line thicker

            int startY = getHeight() / 2;
            int endX = getWidth();

            g2d.drawLine(0, startY, endX, startY);
            g2d.dispose();
        }

        // Draw the button text on top of the background image
        String buttonText = getText();
        if (buttonText != null && !buttonText.isEmpty()) {
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(buttonText);
            int textHeight = fm.getHeight();
            int x = (getWidth() - textWidth) / 2;
            int y = (getHeight() - textHeight) / 2 + fm.getAscent();
            g.setColor(getForeground()); // Use button's foreground color for text
            g.drawString(buttonText, x, y);
        }
    }

    @Override
    protected void paintBorder(Graphics g) {
    }
}
