public class Main {
    public static void main(String[] args) {
        Ingenieur ing = new Ingenieur("Benani", "Youssef", "y.benani@mail.com", "0611111111", 10000, "Développement web");
        Manager man = new Manager("Idrissi", "Khadija", "k.idrissi@mail.com", "0622222222", 12000, "Informatique");

        System.out.println("Ingénieur : " + ing.getNom() + " " + ing.getPrenom()
                + " | Salaire : " + ing.calculerSalaire()
                + " | Spécialité : " + ing.getSpecialite());
        System.out.println("Manager   : " + man.getNom() + " " + man.getPrenom()
                + " | Salaire : " + man.calculerSalaire()
                + " | Service : " + man.getService());
    }
}
