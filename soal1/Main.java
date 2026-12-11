class Hewan {
    protected String jumlahKaki;
    protected String contoh;

    Hewan(String jumlahKaki, String contoh) {
        this.jumlahKaki = jumlahKaki;
        this.contoh = contoh;
    }
    String getNama() { return "hewan berkaki " + jumlahKaki; }
    String getContoh() { return contoh; }
}

class HewanBerkakiDua extends Hewan {
    HewanBerkakiDua() { super("dua", "kangguru, ayam, bebek, dll"); }
}
class HewanBerkakiEnam extends Hewan {
    HewanBerkakiEnam() { super("enam", "capung, nyamuk, kupu-kupu, dll"); }
}
class HewanBerkakiEmpat extends Hewan {
    HewanBerkakiEmpat() { super("empat", "kucing, anjing, kuda, dll"); }
}
class HewanBerkakiDelapan extends Hewan {
    HewanBerkakiDelapan() { super("delapan", "kepiting, belalang, laba-laba, dll"); }
}

public class Main {
    public static void main(String[] args) {
        Hewan[] daftar = {
            new HewanBerkakiDua(), new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(), new HewanBerkakiDelapan()
        };

        System.out.println("Macam-macam hewan:");
        for (Hewan h : daftar) System.out.println("- " + h.getNama());

        System.out.println("Contoh hewan:");
        for (Hewan h : daftar) System.out.println("- " + h.getNama() + ": " + h.getContoh());
    }
}
