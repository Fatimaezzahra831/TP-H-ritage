public class Main {
    public static void main(String[] args) {
        Figure[] figures = {
            new Cercle("Cercle", 5),
            new Rectangle("Rectangle", 4, 6),
            new Triangle("Triangle", 3, 4, 5)
        };
        for (Figure f : figures) {
            f.afficherDetails();
        }
    }
}
