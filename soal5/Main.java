class Produk {
    String judul;
    String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    Komik(String judul, String penulis) { super(judul, penulis); }

    String getInfoProduk() {
        return "Komik: " + judul + " - " + penulis;
    }
}

class Games extends Produk {
    Games(String judul, String penulis) { super(judul, penulis); }

    String getInfoProduk() {
        return "Games: " + judul + " - " + penulis;
    }
}

public class Main {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Mobile Legends", "Moonton");

        System.out.println(komik.getInfoProduk());
        System.out.println(games.getInfoProduk());
    }
}
