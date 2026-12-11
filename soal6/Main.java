class Produk {
    String judul;
    String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    String getInfoProduk() {
        return "Komik: " + judul + " - " + penulis + " (" + jumlahHalaman + " halaman)";
    }
}

class Games extends Produk {
    int waktuMain;

    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    String getInfoProduk() {
        return "Games: " + judul + " - " + penulis + " (waktu main " + waktuMain + " jam)";
    }
}

public class Main {
    public static void main(String[] args) {
        Komik komik = new Komik(250, "Naruto", "Masashi Kishimoto");
        Games games = new Games(40, "Mobile Legends", "Moonton");

        System.out.println(komik.getInfoProduk());
        System.out.println(games.getInfoProduk());
    }
}
