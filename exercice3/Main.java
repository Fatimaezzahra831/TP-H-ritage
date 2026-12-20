public class Main {
    public static void main(String[] args) {
        Vehicule[] vehicules = {
            new Voiture("Clio", 150000, "Clio 5", 2023),
            new Moto("Ninja", 120000, "Kawasaki", 100),
            new Avion("Boeing 737", 90000000, "Royal Air Maroc", 850)
        };

        for (Vehicule v : vehicules) {
            v.emettreSon();            // polymorphisme
            v.afficherInformations();
            System.out.println("----------");
        }
    }
}
