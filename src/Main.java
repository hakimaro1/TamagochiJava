import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Симулятор тамагочи ===");

        System.out.print("Введите имя питомца: ");
        String name = scanner.nextLine();

        System.out.print("Тип (1 - кот, 2 - собака): ");
        CyberPet.Type type = scanner.nextLine().trim().equals("2")
                ? CyberPet.Type.DOG
                : CyberPet.Type.CAT;

        System.out.print("Цвет (Enter = по умолчанию): ");
        String color = scanner.nextLine();
        if (color.isBlank()) color = "рыжий";

        System.out.print("Характер (Enter = по умолчанию): ");
        String character = scanner.nextLine();
        if (character.isBlank()) character = "дружелюбный";

        CyberPet pet = new CyberPet.Builder(name)
                .type(type)
                .color(color)
                .character(character)
                .build();

        pet.attach(new PetObserver.HealthMonitor());

        CareStrategy[] strategies = {
                new CareStrategy.RegularFeed(),
                new CareStrategy.SuperProtein(),
                new CareStrategy.HealingDiet()
        };

        boolean running = true;
        while (running) {
            System.out.println("\n--- Меню ---");
            System.out.println("1. Покормить");
            System.out.println("2. Поиграть");
            System.out.println("3. Статус");
            System.out.println("4. Подождать (время идёт)");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.println("Выберите тип корма:");
                    for (int i = 0; i < strategies.length; i++) {
                        System.out.println((i + 1) + ". " + strategies[i].getName());
                    }
                    System.out.print("Выбор: ");
                    int feedChoice = Integer.parseInt(scanner.nextLine().trim()) - 1;
                    if (feedChoice >= 0 && feedChoice < strategies.length) {
                        strategies[feedChoice].care(pet);
                    } else {
                        System.out.println("Неверный выбор.");
                    }
                }
                case "2" -> pet.play();
                case "3" -> System.out.println(pet);
                case "4" -> pet.tick();
                case "0" -> running = false;
                default -> System.out.println("Неверный пункт меню.");
            }
        }

        System.out.println("До свидания! " + pet.getName() + " будет скучать.");
        scanner.close();
    }
}

/*
import java.util.Locale;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.println("🤖 СИМУЛЯТОР ТАМАГОЧИ 🤖");

System.out.println("Как назовем питомца? ");
String petName = scanner.nextLine().trim();

System.out.println("Кто это будет (кот/собака)");
String petType = scanner.nextLine().trim().toLowerCase();

CyberPet pet = new CyberPet.Builder()
.setPetName(petName)
.setPetType(petType)
.setCareStrategy(new StandardFood())
.build();

pet.addObserver(new SmartMonitor());

System.out.println("\nПоздравляем! Ваш питомец создан!");

while (pet.isAlive()) {
pet.drawPet();
System.out.println("Кличка: " + pet.getName() + " (" + pet.getType() + ")");
System.out.println("❤️ Здоровье: " + pet.getHealth() + "%");
System.out.println("🥣 Сытость: " + pet.getSatiety() + "%");
System.out.println("⚡ Энергия: " + pet.getEnergy() + "%");
System.out.println("-------------------------------");
System.out.println("Действия:");
System.out.println("1. 🥩 Покормить / вылечить");
System.out.println("2. 🎾 Поиграть (тратит силы, но лечит грусть)");
System.out.println("3. 🛌 Уложить спать (восстанавливает энергию)");
System.out.println("4. ⚙️ Изменить рацион питания");
System.out.print("Ваш выбор: ");

int choice = scanner.nextInt();

if (choice == 1) {
pet.performCare();
} else if (choice == 2) {
pet.play();
} else if (choice == 3) {
pet.sleep();
} else if (choice == 4) {
System.out.println("/nВыберите новый рацион:");
System.out.println("1. Обычный корм");
System.out.println("2. Химический протеиновый корм");
System.out.println("3. Лечебная диета (+ к здоровью");
System.out.println("Рацион");
int dietChoice = scanner.nextInt();

if (dietChoice == 1) {
pet.setCareStrategy(new StandardFood());
} else if (choice == 2) {
pet.setCareStrategy(new SuperProtein());
} else if (choice == 3) {
pet.setCareStrategy(new HealingDiet());
} else {
System.out.println("Неизвестный рацион");
}
} else {
System.out.println("Неизвестное действие");
}

pet.changeSatiety(-5);
pet.changeEnergy(-5);
}

System.out.println("\nИгра окончена");

scanner.close();


}
}
 */
