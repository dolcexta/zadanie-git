public class Main {
    public static void main(String[] args) {
        System.out.println("--- Тестирование PolyLine ---");

        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 0);
        Point p3 = new Point(3, 4);
        Point p4 = new Point(0, 0);

        PolyLine line1 = new PolyLine(p1, p2, p3);
        System.out.println("Ломаная 1: " + line1);
        System.out.println("Длина ломаной 1: " + line1.length());

        PolyLine line2 = new PolyLine(p1, p2, p3);
        System.out.println("\nЛоманая 2: " + line2);
        System.out.println("line1.equals(line2): " + line1.equals(line2));

        PolyLine line3 = new PolyLine(p2, p3);
        System.out.println("\nЛоманая 3: " + line3);
        System.out.println("line1.equals(line3): " + line1.equals(line3));

        System.out.println("\nHashCode line1: " + line1.hashCode());
        System.out.println("HashCode line2: " + line2.hashCode());
        System.out.println("HashCode line3: " + line3.hashCode());
        System.out.println("hashCode(line1) == hashCode(line2): " + (line1.hashCode() == line2.hashCode()));

    }
}
