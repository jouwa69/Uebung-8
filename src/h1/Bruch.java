package h1;

public class Bruch {
    public int zaehler, nenner;
    public int zaehlerB, nennerB;

    Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;

        shorten();
    }

    private int ggT(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public void shorten() {
        int teiler = ggT(zaehler, nenner);
        zaehlerB = zaehler / teiler;
        nennerB = nenner / teiler;
    }

    public boolean hasSameValueAs(Bruch b) {
        return this.zaehler * b.nenner == this.nenner * b.zaehler;
    }
}
