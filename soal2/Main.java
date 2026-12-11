class Bangun {
    protected double alas;
    protected double tinggi;

    Bangun(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class Segitiga extends Bangun {
    Segitiga(double alas, double tinggi) { super(alas, tinggi); }

    double hitungLuas() {
        return 0.5 * alas * tinggi; // protected diakses dari subclass
    }
}

public class Main {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 6);
        System.out.println("Luas segitiga = " + s.hitungLuas());
    }
}
