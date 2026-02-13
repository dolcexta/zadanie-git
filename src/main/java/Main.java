import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    // метод для обнуления полей объекта
    public static void nullifyObject(Object obj) throws IllegalAccessException {
        if (obj == null) {
            return;
        }
        Class<?> clazz = obj.getClass();
         while (clazz != null && clazz != Object.class) {
            for (Field field : clazz.getDeclaredFields()) {
                 if (Modifier.isStatic(field.getModifiers()) ||
                        field.getType().isPrimitive() ||
                        Modifier.isFinal(field.getModifiers())) {
                    continue;
                }
                field.setAccessible(true); // Доступ к приватным полям
                field.set(obj, null);      // Устанавливаем null
            }
            clazz = clazz.getSuperclass();
        }
    }

    // Класс Cat
    static class Cat {
        private static String breed = "Persian";
        public String name;
        private int age;
        private List<String> friendsName = new ArrayList<>();

        public Cat(String name, int age, List<String> friendsName) {
            this.name = name;
            this.age = age;
            this.friendsName = friendsName;
        }

        @Override
        public String toString() {
            return "Cat{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", friendsName=" + friendsName +
                    '}';
        }
    }

    // Дополнительный класс для проверки универсальности
    static class Dog {
        private String name;
        private int age;
        private String[] favoriteToys;
        protected double weight;

        public Dog(String name, int age, String[] favoriteToys, double weight) {
            this.name = name;
            this.age = age;
            this.favoriteToys = favoriteToys;
            this.weight = weight;
        }

        @Override
        public String toString() {
            return "Dog{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", favoriteToys=" + Arrays.toString(favoriteToys) +
                    ", weight=" + weight +
                    '}';
        }
    }

    public static void main(String[] args) throws IllegalAccessException {
        // Тест для класса Cat
        Cat cat = new Cat("Vasya", 10, new ArrayList<>(Arrays.asList("Anton", "Oleg", "Igor")));
        System.out.println("Cat до обнуления: " + cat);
        nullifyObject(cat);
        System.out.println("Cat после обнуления: " + cat);

        // Тест для класса Dog (проверка универсальности)
        Dog dog = new Dog("Bobik", 5, new String[]{"мяч", "кость"}, 12.5);
        System.out.println("\nDog до обнуления: " + dog);
        nullifyObject(dog);
        System.out.println("Dog после обнуления: " + dog);
    }
}
