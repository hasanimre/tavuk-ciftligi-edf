import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class FeederMonitor {

    final int KAPASITE = 3;
    ReentrantLock kilit = new ReentrantLock(true);
    Condition degisti = kilit.newCondition();
    ArrayList<Chicken> bekleyenler = new ArrayList<>();
    ArrayList<Chicken> yiyenler = new ArrayList<>();

    public boolean yemekIste(Chicken t) throws InterruptedException {
        kilit.lock();
        try {
            t.yemlikte = false;
            t.kovuldu = false;
            bekleyenler.add(t);
            yerlestir();
            while (!t.yemlikte) {
                long kalan = t.olumZamani - System.currentTimeMillis();
                if (kalan <= 0) {
                    bekleyenler.remove(t);
                    return false;
                }
                degisti.await(kalan, TimeUnit.MILLISECONDS);
            }
            return true;
        } finally {
            kilit.unlock();
        }
    }

    public long yemekYe(Chicken t) throws InterruptedException {
        kilit.lock();
        try {
            long bitis = t.yemeBaslangic + t.C * 1000L;
            while (!t.kovuldu && System.currentTimeMillis() < bitis) {
                degisti.await(bitis - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
            }
            if (t.kovuldu) {
                return Math.max(0, t.kovulmaZamani - t.yemeBaslangic) / 1000;
            }
            yiyenler.remove(t);
            yerlestir();
            return t.C;
        } finally {
            kilit.unlock();
        }
    }

    private void yerlestir() {
        while (!bekleyenler.isEmpty()) {
            Chicken acil = enAcilBekleyen();
            if (yiyenler.size() == KAPASITE) {
                Chicken rahat = enRahatYiyen();
                if (acil.olumZamani >= rahat.olumZamani) break;
                kov(rahat, acil);
            }
            yemligeAl(acil);
        }
        degisti.signalAll();
    }

    private Chicken enAcilBekleyen() {
        Chicken acil = bekleyenler.get(0);
        for (Chicken c : bekleyenler) {
            if (c.olumZamani < acil.olumZamani) acil = c;
        }
        return acil;
    }

    private Chicken enRahatYiyen() {
        Chicken rahat = yiyenler.get(0);
        for (Chicken c : yiyenler) {
            if (c.olumZamani > rahat.olumZamani) rahat = c;
        }
        return rahat;
    }

    private void kov(Chicken rahat, Chicken acil) {
        yiyenler.remove(rahat);
        rahat.kovuldu = true;
        rahat.kovulmaZamani = System.currentTimeMillis();
        Log.yaz("KESINTI: Tavuk " + acil.id + " geldi, Tavuk " + rahat.id + " kovuldu");
    }

    private void yemligeAl(Chicken acil) {
        bekleyenler.remove(acil);
        yiyenler.add(acil);
        acil.yemlikte = true;
        Log.yaz("Tavuk " + acil.id + " yemlige girdi (olume " + (acil.olumZamani - System.currentTimeMillis()) / 1000 + " sn vardi)");
    }

    public String durumYazisi() {
        kilit.lock();
        try {
            String s = "Yemlik: ";
            for (Chicken c : yiyenler) s += "T" + c.id + " ";
            s += "   Bekleyenler: ";
            for (Chicken c : bekleyenler) s += "T" + c.id + " ";
            return s;
        } finally {
            kilit.unlock();
        }
    }
}
