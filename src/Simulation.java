public class Simulation extends Thread {

    Chicken[] tavuklar = new Chicken[10];
    FeederMonitor yemlik = new FeederMonitor();
    int[][] kayit = new int[10][91];
    String baslik;

    public Simulation(int[][] veri, boolean acBasla, String baslik) {
        this.baslik = baslik;
        for (int i = 0; i < 10; i++) {
            tavuklar[i] = new Chicken(i, veri[i][0], veri[i][1], veri[i][2], yemlik, acBasla);
        }
    }

    public void run() {
        MainWindow pencere = new MainWindow(tavuklar, yemlik, baslik);
        long baslangic = System.currentTimeMillis();
        Log.baslangic = baslangic;
        for (Chicken t : tavuklar) {
            t.tokBaslangic = baslangic;
            t.start();
        }

        try {
            for (int sn = 0; sn <= 90; sn++) {
                long bekle = baslangic + sn * 1000L - System.currentTimeMillis();
                if (bekle > 0) Thread.sleep(bekle);
                for (int i = 0; i < 10; i++) {
                    kayit[i][sn] = tavuklar[i].doygunluk();
                }
            }
        } catch (InterruptedException e) {
            return;
        }

        int olen = 0;
        for (Chicken t : tavuklar) {
            if (t.durum == ChickenState.OLU) olen++;
            t.interrupt();
        }
        Log.yaz("Simulasyon bitti. Olen tavuk sayisi: " + olen);
        pencere.durdur();
        new GraphPanel(kayit, baslik + " - Olen tavuk: " + olen).goster();
    }
}
