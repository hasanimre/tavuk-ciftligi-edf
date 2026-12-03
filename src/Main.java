import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        int[][] veri = {
                {15, 20, 25},
                {4, 15, 6},
                {12, 25, 22},
                {5, 12, 7},
                {15, 30, 28},
                {6, 18, 8},
                {10, 22, 15},
                {3, 10, 4},
                {14, 28, 24},
                {7, 19, 10}
        };

        String[] senaryolar = {
                "Normal veri seti",
                "Degistirilmis veri seti",
                "Degistirilmis veri seti (hepsi ac baslar)"
        };

        int secim;
        if (args.length > 0) {
            secim = Integer.parseInt(args[0]);
        } else {
            secim = JOptionPane.showOptionDialog(null, "Senaryo secin", "EDF Tavuk Ciftligi",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, senaryolar, senaryolar[0]);
        }
        if (secim < 0) return;

        if (secim > 0) {
            veri[0][2] = 10;
            veri[2][2] = 11;
            veri[8][2] = 12;
        }

        new Simulation(veri, secim == 2, senaryolar[secim]).start();
    }
}
