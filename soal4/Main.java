class Hewan {
    String nama;

    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends Hewan {
    String display() {
        return nama;
    }
}

public class Main {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();
        kucing.nama = "Tom";
        kucing.makan();
        System.out.println(kucing.display());
    }
}
