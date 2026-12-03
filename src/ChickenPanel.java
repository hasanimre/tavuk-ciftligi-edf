import javax.swing.*;
import java.awt.*;

public class ChickenPanel extends JPanel {

    Chicken t;
    JLabel durumYazisi = new JLabel("", JLabel.CENTER);
    JProgressBar yeme = new JProgressBar();
    JProgressBar tokluk = new JProgressBar();
    JProgressBar olum = new JProgressBar();

    public ChickenPanel(Chicken t) {
        this.t = t;
        setLayout(new GridLayout(7, 1));
        setBorder(BorderFactory.createTitledBorder("Tavuk " + t.id + "  (C=" + t.C + ", T=" + t.T + ", S=" + t.S + ")"));
        durumYazisi.setFont(new Font("Arial", Font.BOLD, 18));
        yeme.setStringPainted(true);
        tokluk.setStringPainted(true);
        olum.setStringPainted(true);
        yeme.setForeground(new Color(0, 150, 0));
        tokluk.setForeground(new Color(40, 90, 200));
        olum.setForeground(new Color(200, 40, 40));

        add(durumYazisi);
        add(new JLabel("Yeme ilerlemesi:"));
        add(yeme);
        add(new JLabel("Kalan tokluk:"));
        add(tokluk);
        add(new JLabel("Olume kalan sure:"));
        add(olum);
    }

    public void guncelle() {
        durumYazisi.setText(t.durum.toString());
        if (t.durum == ChickenState.YIYOR) setBackground(new Color(110, 210, 110));
        else if (t.durum == ChickenState.TOK) setBackground(new Color(120, 170, 255));
        else if (t.durum == ChickenState.ACIKTI) setBackground(new Color(255, 180, 70));
        else setBackground(Color.GRAY);

        ayarla(yeme, t.yemeSuresi(), t.C);
        ayarla(tokluk, t.kalanTokluk(), t.T);
        ayarla(olum, t.olumeKalan(), t.S);
    }

    private void ayarla(JProgressBar bar, double deger, int max) {
        bar.setValue((int) (deger * 100 / max));
        bar.setString((int) deger + " / " + max + " sn");
    }
}
