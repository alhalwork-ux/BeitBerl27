package HW_20_12_26;

public class Zoo {

    public static int feedAll(Animal[] animals) {
        int total = 0;
        for (int i = 0; i < animals.length; i++) {
            animals[i].feed();
            total += animals[i].dailyFoodGrams();
        }
        return total;
    }

    public static void startSwimming(Swimmable[] swimmers) {
        for (int i = 0; i < swimmers.length; i++) {
            swimmers[i].swim();
        }
    }

    public static void startFlying(Flyable[] flyers) {
        for (int i = 0; i < flyers.length; i++) {
            flyers[i].fly();
        }
    }

    public static void main(String[] args) {
        Animal[] animals = {
                new Lion("Leo", 120),
                new Duck("Sunny", 2, 80),
                new Penguin("Pip", 12, 70),
                new Eagle("Sky", 5, 190),
                new Dolphin("Coral", 150),
                new Duck("Rio", 3, 95)
        };

        // 1. считаем, сколько кого
        int swimCount = 0;
        int flyCount = 0;
        for (int i = 0; i < animals.length; i++) {
            if (animals[i] instanceof Swimmable) swimCount++;
            if (animals[i] instanceof Flyable) flyCount++;   // не else if!
        }

        // 2. создаём массивы точного размера
        Swimmable[] swimmers = new Swimmable[swimCount];
        Flyable[] flyers = new Flyable[flyCount];

        // 3. заполняем с приведением типа, сохраняя порядок
        int s = 0;
        int f = 0;
        for (int i = 0; i < animals.length; i++) {
            if (animals[i] instanceof Swimmable) {
                swimmers[s] = (Swimmable) animals[i];
                s++;
            }
            if (animals[i] instanceof Flyable) {
                flyers[f] = (Flyable) animals[i];
                f++;
            }
        }

        // 4. запускаем действия
        System.out.println("=== Feeding ===");
        int total = feedAll(animals);
        System.out.println("Total food: " + total + " g");

        System.out.println("=== Swimming ===");
        startSwimming(swimmers);

        System.out.println("=== Flying ===");
        startFlying(flyers);
    }
}