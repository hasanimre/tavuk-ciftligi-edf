import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainWindow extends JFrame implements ActionListener {

    ChickenPanel[] paneller = new ChickenPanel[10];
    FeederMonitor yemlik;
    JLabel ustYazi = new JLabel();
    Timer timer = new Timer(100, this);
    long baslangic = System.currentTimeMillis();

    public MainWindow(Chicken[] tavuklar, FeederMonitor yemlik, String baslik) {
        super("EDF Tavuk Ciftligi - " + baslik);
        this.yemlik = yemlik;

        JPanel orta = new JPanel(new GridLayout(2, 5, 5, 5));
        for (int i = 0; i < 10; i++) {
            paneller[i] = new ChickenPanel(tavuklar[i]);
            orta.add(paneller[i]);
        }
        ustYazi.setFont(new Font("Monospaced", Font.BOLD, 16));
        add(ustYazi, BorderLayout.NORTH);
        add(orta, BorderLayout.CENTER);

        setSize(1400, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        timer.start();
    }

    public void actionPerformed(ActionEvent e) {
        long sn = (System.currentTimeMillis() - baslangic) / 1000;
        ustYazi.setText(" Sure: " + sn + " / 90 sn      " + yemlik.durumYazisi());
        for (ChickenPanel p : paneller) p.guncelle();
    }

    public void durdur() {
        timer.stop();
        ustYazi.setText(" Simulasyon bitti (90 sn)");
    }
}
