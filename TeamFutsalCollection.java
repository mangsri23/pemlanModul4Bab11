package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class TeamFutsalCollection {

    static class Player implements Comparable<Player> {
        int nomor;
        int tinggiBadan;
        int beratBadan;
        String tim;

        public Player(int nomor, int tinggiBadan, int beratBadan, String tim) {
            this.nomor       = nomor;
            this.tinggiBadan = tinggiBadan;
            this.beratBadan  = beratBadan;
            this.tim         = tim;
        }

        @Override
        public int compareTo(Player other) {
            return Integer.compare(this.tinggiBadan, other.tinggiBadan);
        }

        @Override
        public String toString() {
            return String.format("| %-5d | %-18d | %-16d |", nomor, tinggiBadan, beratBadan);
        }
    }

    static final Comparator<Player> BY_TINGGI_ASC  = Comparator.comparingInt(p -> p.tinggiBadan);
    static final Comparator<Player> BY_TINGGI_DESC = BY_TINGGI_ASC.reversed();
    static final Comparator<Player> BY_BERAT_ASC   = Comparator.comparingInt(p -> p.beratBadan);
    static final Comparator<Player> BY_BERAT_DESC  = BY_BERAT_ASC.reversed();


    static void cetakHeader(String judul) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  " + judul);
        System.out.println("=".repeat(50));
        System.out.println("| No    | Tinggi Badan (cm)   | Berat Badan (kg)  |");
        System.out.println("-".repeat(50));
    }

    static void cetakPemain(List<Player> list) {
        for (Player p : list) {
            System.out.println(p);
        }
        System.out.println("=".repeat(50));
    }

    static ArrayList<Player> sortTinggiAsc(ArrayList<Player> list) {
        ArrayList<Player> sorted = new ArrayList<>(list);
        Collections.sort(sorted, BY_TINGGI_ASC);       // Collections.sort + Comparator
        return sorted;
    }

    static ArrayList<Player> sortTinggiDesc(ArrayList<Player> list) {
        ArrayList<Player> sorted = new ArrayList<>(list);
        Collections.sort(sorted, BY_TINGGI_DESC);
        return sorted;
    }

    static ArrayList<Player> sortBeratAsc(ArrayList<Player> list) {
        ArrayList<Player> sorted = new ArrayList<>(list);
        Collections.sort(sorted, BY_BERAT_ASC);
        return sorted;
    }

    static ArrayList<Player> sortBeratDesc(ArrayList<Player> list) {
        ArrayList<Player> sorted = new ArrayList<>(list);
        Collections.sort(sorted, BY_BERAT_DESC);
        return sorted;
    }

    static void tampilMaxMin(ArrayList<Player> list, String namaTim) {
        // Collections.max/min menggunakan Comparator
        Player maxTinggiPemain = Collections.max(list, BY_TINGGI_ASC);
        Player minTinggiPemain = Collections.min(list, BY_TINGGI_ASC);
        Player maxBeratPemain  = Collections.max(list, BY_BERAT_ASC);
        Player minBeratPemain  = Collections.min(list, BY_BERAT_ASC);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("  NILAI MAX & MIN - " + namaTim);
        System.out.println("=".repeat(50));
        System.out.printf("  Tinggi Badan Maksimum : %d cm  (Pemain #%d)%n",
                maxTinggiPemain.tinggiBadan, maxTinggiPemain.nomor);
        System.out.printf("  Tinggi Badan Minimum  : %d cm  (Pemain #%d)%n",
                minTinggiPemain.tinggiBadan, minTinggiPemain.nomor);
        System.out.printf("  Berat Badan Maksimum  : %d kg  (Pemain #%d)%n",
                maxBeratPemain.beratBadan, maxBeratPemain.nomor);
        System.out.printf("  Berat Badan Minimum   : %d kg  (Pemain #%d)%n",
                minBeratPemain.beratBadan, minBeratPemain.nomor);
        System.out.println("=".repeat(50));
    }

    static ArrayList<Player> copyTimB(ArrayList<Player> timB) {
        ArrayList<Player> timC = new ArrayList<>(Collections.nCopies(timB.size(), null));
        Collections.copy(timC, timB);  // Collections.copy(dst, src)

        // Ubah label tim menjadi "C" (deep copy field tim)
        for (int i = 0; i < timC.size(); i++) {
            Player ori = timC.get(i);
            timC.set(i, new Player(ori.nomor, ori.tinggiBadan, ori.beratBadan, "C"));
        }
        return timC;
    }

    static int cariJumlahTinggi(ArrayList<Player> sortedList, int target) {

        Player kunci = new Player(0, target, 0, "");
        int idx = Collections.binarySearch(sortedList, kunci, BY_TINGGI_ASC);

        if (idx < 0) return 0;  // tidak ditemukan

       
        int count = 1;
        int left  = idx - 1;
        while (left >= 0 && sortedList.get(left).tinggiBadan == target) { count++; left--; }
        int right = idx + 1;
        while (right < sortedList.size() && sortedList.get(right).tinggiBadan == target) { count++; right++; }
        return count;
    }


    static int cariJumlahBerat(ArrayList<Player> sortedList, int target) {
        Player kunci = new Player(0, 0, target, "");
        int idx = Collections.binarySearch(sortedList, kunci, BY_BERAT_ASC);

        if (idx < 0) return 0;

        int count = 1;
        int left  = idx - 1;
        while (left >= 0 && sortedList.get(left).beratBadan == target) { count++; left--; }
        int right = idx + 1;
        while (right < sortedList.size() && sortedList.get(right).beratBadan == target) { count++; right++; }
        return count;
    }


    public static void main(String[] args) {

        // ---------- DATA TIM A ----------
        ArrayList<Player> timA = new ArrayList<>(Arrays.asList(
            new Player(1,  168, 50, "A"),
            new Player(2,  170, 60, "A"),
            new Player(3,  165, 56, "A"),
            new Player(4,  168, 55, "A"),
            new Player(5,  172, 60, "A"),
            new Player(6,  170, 70, "A"),
            new Player(7,  169, 66, "A"),
            new Player(8,  165, 56, "A"),
            new Player(9,  171, 72, "A"),
            new Player(10, 166, 56, "A")
        ));

        // ---------- DATA TIM B ----------
        ArrayList<Player> timB = new ArrayList<>(Arrays.asList(
            new Player(1,  170, 66, "B"),
            new Player(2,  167, 60, "B"),
            new Player(3,  165, 59, "B"),
            new Player(4,  166, 58, "B"),
            new Player(5,  168, 58, "B"),
            new Player(6,  175, 71, "B"),
            new Player(7,  172, 68, "B"),
            new Player(8,  171, 68, "B"),
            new Player(9,  168, 65, "B"),
            new Player(10, 169, 60, "B")
        ));

        //Soal 1 — Pengurutan, Max/Min & Copy Tim
        System.out.println("\n" + "=".repeat(55));
        System.out.println("    SOAL 1 — PENGURUTAN, MAX/MIN & COPY TIM");
        System.out.println("=".repeat(55));

        
        ArrayList<Player> semuaPemain = new ArrayList<>();
        semuaPemain.addAll(timA);
        semuaPemain.addAll(timB);

        //1a. Tinggi Badan 
        cetakHeader("1a. SORT TINGGI BADAN — ASCENDING  (Collections.sort)");
        cetakPemain(sortTinggiAsc(semuaPemain));

        cetakHeader("1a. SORT TINGGI BADAN — DESCENDING (Collections.sort)");
        cetakPemain(sortTinggiDesc(semuaPemain));

        //1b. Berat Badan
        cetakHeader("1b. SORT BERAT BADAN — ASCENDING   (Collections.sort)");
        cetakPemain(sortBeratAsc(semuaPemain));

        cetakHeader("1b. SORT BERAT BADAN — DESCENDING  (Collections.sort)");
        cetakPemain(sortBeratDesc(semuaPemain));

        //1c. Max & Min
        tampilMaxMin(timA, "TIM A");
        tampilMaxMin(timB, "TIM B");

        //1d. Copy Tim B → Tim C
        ArrayList<Player> timC = copyTimB(timB);
        cetakHeader("1d. TIM C — Salinan Tim B  (Collections.copy)");
        cetakPemain(timC);

        // Soal 2 — Binary Search
        System.out.println("\n" + "=".repeat(55));
        System.out.println("         SOAL 2 — BINARY SEARCH");
        System.out.println("=".repeat(55));

        //2a. Tampilkan info ArrayList
        System.out.println("\n[2a] ArrayList timA (" + timA.size() + " pemain) dan");
        System.out.println("     ArrayList timB (" + timB.size() + " pemain) sudah dibentuk terpisah.");

        // Sort 
        ArrayList<Player> timBSortedTinggi = new ArrayList<>(timB);
        Collections.sort(timBSortedTinggi, BY_TINGGI_ASC);

        ArrayList<Player> timASortedBerat = new ArrayList<>(timA);
        Collections.sort(timASortedBerat, BY_BERAT_ASC);

        //2b. Binary Search tinggi di Tim B
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  [2b] Binary Search Tinggi Badan Tim B");
        System.out.println("       (Collections.binarySearch — sorted by tinggi)");
        System.out.println("=".repeat(55));
        int jml168 = cariJumlahTinggi(timBSortedTinggi, 168);
        int jml160 = cariJumlahTinggi(timBSortedTinggi, 160);
        System.out.printf("  Pemain tinggi 168 cm : %d orang  %s%n",
                jml168, jml168 > 0 ? "-> DITEMUKAN" : "-> TIDAK DITEMUKAN");
        System.out.printf("  Pemain tinggi 160 cm : %d orang  %s%n",
                jml160, jml160 > 0 ? "-> DITEMUKAN" : "-> TIDAK DITEMUKAN");

        //2c. Binary Search berat di Tim A
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  [2c] Binary Search Berat Badan Tim A");
        System.out.println("       (Collections.binarySearch — sorted by berat)");
        System.out.println("=".repeat(55));
        int jml56 = cariJumlahBerat(timASortedBerat, 56);
        int jml53 = cariJumlahBerat(timASortedBerat, 53);
        System.out.printf("  Pemain berat 56 kg : %d orang  %s%n",
                jml56, jml56 > 0 ? "-> DITEMUKAN" : "-> TIDAK DITEMUKAN");
        System.out.printf("  Pemain berat 53 kg : %d orang  %s%n",
                jml53, jml53 > 0 ? "-> DITEMUKAN" : "-> TIDAK DITEMUKAN");

        //2d. Irisan tinggi & berat Tim A vs Tim B
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  [2d] Pemain Tim A dengan Tinggi/Berat sama di Tim B");
        System.out.println("=".repeat(55));

        // Kumpulkan nilai tinggi & berat dari Tim B ke TreeSet (sorted set)
        TreeSet<Integer> tinggiTimB = new TreeSet<>();
        TreeSet<Integer> beratTimB  = new TreeSet<>();
        for (Player p : timB) {
            tinggiTimB.add(p.tinggiBadan);
            beratTimB.add(p.beratBadan);
        }

        System.out.println("\n  >> TINGGI BADAN sama dengan Tim B:");
        boolean adaTinggi = false;
        for (Player p : timA) {
            if (tinggiTimB.contains(p.tinggiBadan)) {
                System.out.printf("     Pemain A#%-2d | tinggi %d cm%n", p.nomor, p.tinggiBadan);
                adaTinggi = true;
            }
        }
        if (!adaTinggi) System.out.println("     Tidak ada pemain dengan tinggi yang sama.");

        System.out.println("\n  >> BERAT BADAN sama dengan Tim B:");
        boolean adaBerat = false;
        for (Player p : timA) {
            if (beratTimB.contains(p.beratBadan)) {
                System.out.printf("     Pemain A#%-2d | berat %d kg%n", p.nomor, p.beratBadan);
                adaBerat = true;
            }
        }
        if (!adaBerat) System.out.println("     Tidak ada pemain dengan berat yang sama.");

        System.out.println("\n" + "=".repeat(55));
        System.out.println("                 PROGRAM SELESAI");
        System.out.println("=".repeat(55));
    }
}


