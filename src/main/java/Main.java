public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(10, 10);

        Line original = new Line(p1, p2);

        Line copy = original.clone();

        System.out.println("Линии равны по состоянию: " + original.equals(copy));

        System.out.println("Ссылки на объекты Line разные: " + (original != copy));
        System.out.println("Ссылки на Point start разные: " + (original.start != copy.start));
        System.out.println("Ссылки на Point end разные: " + (original.end != copy.end));

        copy.start.x = 999;
        System.out.println("X начала оригинала после изменения копии: " + original.start.x);
        System.out.println("X начала копии: " + copy.start.x);
    }
}
