public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(5, 10);
        Point p2 = new Point(5, 10);
        Point p3 = p1.clone();

        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p1 == p2: " + (p1 == p2));

        System.out.println("p1.equals(p3): " + p1.equals(p3));
        System.out.println("p1 == p3: " + (p1 == p3));

        // Проверка, что это действительно новый объект
        p3.x = 100;
        System.out.println("p1.x: " + p1.x);
        System.out.println("p3.x: " + p3.x);
    }
}