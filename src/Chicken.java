public class Chicken extends Thread {

    int id, C, T, S;
    boolean acBasla;
    FeederMonitor yemlik;

    volatile ChickenState durum = ChickenState.TOK;
    volatile long tokBaslangic, tokSure, olumZamani, yemeBaslangic;

    boolean yemlikte, kovuldu;
    long kovulmaZamani;

    public Chicken(int id, int C, int T, int S, FeederMonitor yemlik, boolean acBasla) {
        this.id = id;
        this.C = C;
        this.T = T;
        this.S = S;
        this.yemlik = yemlik;
        this.acBasla = acBasla;
        tokSure = acBasla ? 0 : T * 1000L;
    }

    public void run() {
        long tokluk = tokSure;
        try {
            while (true) {
                tokBaslangic = System.currentTimeMillis();
                tokSure = tokluk;
                durum = ChickenState.TOK;
                Thread.sleep(tokluk);

                olumZamani = System.currentTimeMillis() + S * 1000L;
                durum = ChickenState.ACIKTI;
                Log.yaz("Tavuk " + id + " acikti");

                long yenen = 0;
                while (yenen == 0) {
                    if (!yemlik.yemekIste(this)) {
                        durum = ChickenState.OLU;
                        Log.yaz("Tavuk " + id + " ACLIKTAN OLDU");
                        return;
                    }
                    yemeBaslangic = System.currentTimeMillis();
                    durum = ChickenState.YIYOR;
                    yenen = yemlik.yemekYe(this) / 1000;
                    durum = ChickenState.ACIKTI;
                }

                if (yenen >= C) {
                    tokluk = T * 1000L;
                } else {
                    tokluk = T * 1000L * yenen / C;
                    Log.yaz("Tavuk " + id + " kovuldu, " + yenen + " sn yedi");
                }
            }
        } catch (InterruptedException e) {
        }
    }

    double yemeSuresi() {
        if (durum != ChickenState.YIYOR) return 0;
        return Math.min(C, (System.currentTimeMillis() - yemeBaslangic) / 1000.0);
    }

    double kalanTokluk() {
        if (durum != ChickenState.TOK) return 0;
        return Math.max(0, (tokBaslangic + tokSure - System.currentTimeMillis()) / 1000.0);
    }

    double olumeKalan() {
        if (durum == ChickenState.OLU) return 0;
        if (durum != ChickenState.ACIKTI) return S;
        return Math.max(0, (olumZamani - System.currentTimeMillis()) / 1000.0);
    }

    int doygunluk() {
        if (durum == ChickenState.TOK) return (int) (100 * kalanTokluk() / T);
        if (durum == ChickenState.YIYOR) return (int) (100 * yemeSuresi() / C);
        if (durum == ChickenState.ACIKTI) return (int) (-100 * (S - olumeKalan()) / S);
        return -100;
    }
}
