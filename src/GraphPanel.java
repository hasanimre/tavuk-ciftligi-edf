import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class GraphPanel extends JPanel {

    int[][] veri;
    String baslik;
    int x0 = 60, y0 = 50, w, h;
    Color[] renkler = {
            Color.BLUE, Color.RED, new Color(0, 150, 0), Color.ORANGE, Color.MAGENTA,
            Color.CYAN, Color.PINK, Color.DARK_GRAY, new Color(150, 75, 0), new Color(128, 0, 128)
    };

    public GraphPanel(int[][] veri, String baslik) {
        this.veri = veri;
        this.baslik = baslik;
        setPreferredSize(new Dimension(1200, 600));
        setBackground(Color.WHITE);
    }

    int x(int sn) {
        return x0 + sn * w / 90;
    }

    int y(int yuzde) {
        return y0 + (100 - yuzde) * h / 200;
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        w = getWidth() - 200;
        h = getHeight() - 110;
        ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(new Font("Arial", Font.PLAIN, 13));

        g.setColor(Color.BLACK);
        g.drawString(baslik + "   (+%100 tam tok, -%100 acliktan oldu)", x0, 25);
        g.drawString("Zaman (sn)", x0 + w / 2, y0 + h + 40);

        for (int yuzde = -100; yuzde <= 100; yuzde += 25) {
            g.setColor(yuzde == 0 ? Color.BLACK : Color.LIGHT_GRAY);
            g.drawLine(x0, y(yuzde), x0 + w, y(yuzde));
            g.setColor(Color.BLACK);
            g.drawString(yuzde < 0 ? "-%" + (-yuzde) : "%" + yuzde, 15, y(yuzde) + 5);
        }
        for (int sn = 0; sn <= 90; sn += 10) {
            g.drawString("" + sn, x(sn) - 5, y0 + h + 20);
        }

        ((Graphics2D) g).setStroke(new BasicStroke(2));
        for (int i = 0; i < veri.length; i++) {
            g.setColor(renkler[i]);
            for (int sn = 1; sn <= 90; sn++) {
                g.drawLine(x(sn - 1), y(veri[i][sn - 1]), x(sn), y(veri[i][sn]));
            }
            g.fillRect(x0 + w + 30, y0 + i * 25, 20, 4);
            g.drawString("Tavuk " + i, x0 + w + 60, y0 + i * 25 + 6);
        }
    }

    public void goster() {
        setSize(1200, 600);
        BufferedImage resim = new BufferedImage(1200, 600, BufferedImage.TYPE_INT_RGB);
        print(resim.getGraphics());
        try {
            ImageIO.write(resim, "png", new File("grafik.png"));
        } catch (Exception e) {
            System.out.println("Grafik kaydedilemedi");
        }

        JFrame f = new JFrame("Sonuc Grafigi");
        f.add(this);
        f.pack();
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
