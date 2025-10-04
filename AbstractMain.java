abstract class Kendaraan {
    abstract void jalan();  // abstract method

    void info() {
        System.out.println("Ini adalah kendaraan.");
    }
}

class Mobil extends Kendaraan {
    @Override
    void jalan() {
        System.out.println("Mobil berjalan dengan 4 roda.");
    }
}

class Motor extends Kendaraan {
    @Override
    void jalan() {
        System.out.println("Motor berjalan dengan 2 roda.");
    }
}

public class AbstractMain {
    public static void main(String[] args) {
        Kendaraan k1 = new Mobil();
        Kendaraan k2 = new Motor();

        k1.info();
        k1.jalan();
        k2.info();
        k2.jalan();
    }
}
