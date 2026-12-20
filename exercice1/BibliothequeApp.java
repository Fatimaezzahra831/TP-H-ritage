public class BibliothequeApp {
    public static void main(String[] args) {
        Adherent adherent = new Adherent("Alami", "Sara", "sara.alami@mail.com", "0612345678", 22, 101);
        Auteur auteur = new Auteur("Mahfouz", "Naguib", "naguib@mail.com", "0600000000", 80, 7);
        Livre livre = new Livre(123456, "Impasse des deux palais", auteur);

        System.out.println(adherent);
        System.out.println(livre);
    }
}
