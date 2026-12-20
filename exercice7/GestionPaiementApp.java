public class GestionPaiementApp {
    public static void main(String[] args) {
        Commande c1 = new Commande(1500, new CarteCredit("TX-001", "4111-1111-1111-1111"));
        Commande c2 = new Commande(799.99, new PayPal("TX-002", "client@mail.com"));

        c1.processPayment();
        c2.processPayment();
    }
}
