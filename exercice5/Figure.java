public abstract class Figure {
    protected String nom;

    public Figure(String nom) { this.nom = nom; }

    public abstract double calculerAire();
    public abstract double calculerPerimetre();

    public void afficherDetails() {
        System.out.printf("Figure : %s | Aire : %.2f | Périmètre : %.2f%n",
                nom, calculerAire(), calculerPerimetre());
    }
}
