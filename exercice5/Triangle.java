public class Triangle extends Figure {
    private double a, b, c;

    public Triangle(String nom, double a, double b, double c) {
        super(nom);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double calculerAire() {
        double p = (a + b + c) / 2;                       // formule de Héron
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double calculerPerimetre() { return a + b + c; }
}
