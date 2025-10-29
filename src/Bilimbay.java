import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Bilimbay {
    public static void main(String[] args) {
        FruitService ser = new FruitService();

        ser.addFruit(new Apple("Red", 5, 150));
        ser.addFruit(new Banana("Yellow", 2.2, 380));
        ser.addFruit(new Mango("Green", 1.3, 230));
        ser.addFruit(new Apple("Green", 1, 30));

        System.out.println(" Все фрукты ");
        ser.showAll();

        System.out.println("\n Сортировка по весу ");
        ser.sortByWeight();
        ser.showAll();

        System.out.println("\n Фильтр по цвету (Green)");
        ser.filterByColor("Green");

        System.out.println("\n Поиск по имени (Apple)");
        ser.searchByName("Apple");
    }
}

class Fruit {
    String name;
    String color;
    double weight;
    double price;

    Fruit(String name, String color, double weight, double price) {
        this.name = name;
        this.color = color;
        this.weight = weight;
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " (" + color + "), weight: " + weight + "g, price: $" + price;
    }
}

class Apple extends Fruit {
    Apple(String color, double weight, double price) {
        super("Apple", color, weight, price);
    }
}

class Banana extends Fruit {
    Banana(String color, double weight, double price) {
        super("Banana", color, weight, price);
    }
}

class Mango extends Fruit {
    Mango(String color, double weight, double price) {
        super("Mango", color, weight, price);
    }
}

class FruitService {
    List<Fruit> fruits = new ArrayList<>();

    void addFruit(Fruit fruit) {
        fruits.add(fruit);
    }

    void sortByWeight() {
        fruits.sort(Comparator.comparingDouble(f -> f.weight));
    }

    void filterByColor(String color) {
        for (Fruit f : fruits) {
            if (f.color.equalsIgnoreCase(color)) {
                System.out.println(f);
            }
        }
    }

    void searchByName(String name) {
        for (Fruit f: fruits) {
            if (f.name.equalsIgnoreCase(name)) {
                System.out.println(f);
            }
        }
    }

    void showAll() {
        for (Fruit f : fruits) {
            System.out.println(f);
        }
    }
}