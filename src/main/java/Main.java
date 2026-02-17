public class Main {
    public static void main(String[] args) {
        // Создание соусов с допустимыми значениями остроты
        Sauce sauce1 = new Sauce("Чили", Spiciness.VERY_SPICY);
        Sauce sauce2 = new Sauce("Кетчуп", Spiciness.NOT_SPICY);
        Sauce sauce3 = new Sauce("Шрирача", Spiciness.SPICY);

        // Вывод текстового представления
        System.out.println(sauce1);
        System.out.println(sauce2);
        System.out.println(sauce3);

    }
}
