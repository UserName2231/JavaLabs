package lab3;

public class Main {
    public static void main(String[] args) {
        Vector[] vectors = new Vector[] {
                new Vector(1, 2, 3),
                new Vector(2, 4, 6),
                new Vector(-3, 2, 1),
                new Vector(5, -1, 0)
        };

        System.out.println("Модуль вектора 1: " + vectors[0].module());

        Vector sum = vectors[0].add(vectors[1]);
        System.out.println("Сумма 1 и 2: " + sum);

        checkPair(vectors[0], vectors[1]);
        checkPair(vectors[0], vectors[2]);
        checkPair(vectors[0], vectors[3]);
    }

    public static void checkPair(Vector v1, Vector v2) {
        System.out.println("\nПроверка векторов " + v1 + " и " + v2 + ":");

        double scalar = v1.scalarProduct(v2);
        if (Math.abs(scalar) < 0.00001) {
            System.out.println("-> Векторы ортогональны");
        }

        double crossX = v1.getY() * v2.getZ() - v1.getZ() * v2.getY();
        double crossY = v1.getZ() * v2.getX() - v1.getX() * v2.getZ();
        double crossZ = v1.getX() * v2.getY() - v1.getY() * v2.getX();

        if (Math.abs(crossX) < 0.00001 && Math.abs(crossY) < 0.00001 && Math.abs(crossZ) < 0.00001) {
            System.out.println("-> Векторы коллинеарны");
        }
    }
}