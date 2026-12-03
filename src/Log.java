public class Log {

    static long baslangic = System.currentTimeMillis();

    static void yaz(String mesaj) {
        long gecen = System.currentTimeMillis() - baslangic;
        System.out.println("[" + gecen / 1000.0 + " sn] " + mesaj);
    }
}
