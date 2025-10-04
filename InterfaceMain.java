interface Kendali {
    void hidupkan();
    void matikan();
}

class Televisi implements Kendali {
    public void hidupkan() {
        System.out.println("Televisi dinyalakan.");
    }
    public void matikan() {
        System.out.println("Televisi dimatikan.");
    }
}

class Radio implements Kendali {
    public void hidupkan() {
        System.out.println("Radio dinyalakan.");
    }
    public void matikan() {
        System.out.println("Radio dimatikan.");
    }
}

public class InterfaceMain {
    public static void main(String[] args) {
        Kendali tv = new Televisi();
        Kendali radio = new Radio();

        tv.hidupkan();
        tv.matikan();

        radio.hidupkan();
        radio.matikan();
    }
}
