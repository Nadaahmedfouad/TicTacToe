import javax.swing.*;
import java.awt.*;

class BackgroundPanel extends JPanel
//ana 3amlt custom class byrsem el photo ely given w yekhleha background le start page
{

    private Image backgroundImage;

    public BackgroundPanel(Image backgroundImage) {
        this.backgroundImage = backgroundImage;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Scale the image to fit the size of the panel
        g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
    }
}