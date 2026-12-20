public class GestionBibliotheque {
    public static void main(String[] args) {
        Livre livre1 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry");
        Livre livre2 = new Livre("Les Misérables", "Victor Hugo");
        DVD dvd1 = new DVD("Inception", "Christopher Nolan");
        Utilisateur u1 = new Utilisateur("Sara");
        Utilisateur u2 = new Utilisateur("Omar");

        u1.emprunterObjet(livre1);
        u1.emprunterObjet(dvd1);
        u2.emprunterObjet(livre1);   // déjà emprunté
        u2.emprunterObjet(livre2);

        livre1.retourner();
        dvd1.retourner();
        dvd1.retourner();            // n'était plus emprunté
    }
}
