public interface CareStrategy {
    String getName();
    void care(CyberPet pet);

    class RegularFeed implements CareStrategy {
        @Override
        public String getName() {
            return "Обычный корм (+15 сытости)";
        }

        @Override
        public void care(CyberPet pet) {
            pet.changeSatiety(15);
            System.out.println(pet.getName() + " поел обычный корм.");
        }
    }

    class SuperProtein implements CareStrategy {
        @Override
        public String getName() {
            return "Супер-протеин (+40 энергии, -10 здоровья)";
        }

        @Override
        public void care(CyberPet pet) {
            pet.changeEnergy(40);
            pet.changeHealth(-10);
            System.out.println(pet.getName() + " съел супер-протеин!");
        }
    }

    class HealingDiet implements CareStrategy {
        @Override
        public String getName() {
            return "Лечебная диета (+20 здоровья, -5 энергии)";
        }

        @Override
        public void care(CyberPet pet) {
            pet.changeHealth(20);
            pet.changeEnergy(-5);
            System.out.println(pet.getName() + " на лечебной диете.");
        }
    }
}

/*
interface CareStrategy {
void execute(CyberPet pet);
String getActionName();
}

class StandardFood implements CareStrategy {
@Override
public void execute(CyberPet pet) {
pet.changeSatiety(25); // Хорошо насыщает
pet.changeEnergy(5); // Чуть-чуть дает сил
System.out.println("🍗 Питомцу скормлен вкусный домашний паштет!");
}
@Override
public String getActionName() { return "Обычный корм"; }
}

class SuperProtein implements CareStrategy {
@Override
public void execute(CyberPet pet) {
pet.changeEnergy(40); // Дает огромный прилив сил
pet.changeSatiety(10);
pet.changeHealth(-15); // Но бьет по печени и здоровью!
System.out.println("⚡ В миску добавлен химический супер-протеин! Питомец гиперактивен, но тяжело дышит...");
}
@Override
public String getActionName() { return "Супер-протеин"; }
}

class HealingDiet implements CareStrategy {
@Override
public void execute(CyberPet pet) {
pet.changeHealth(30); // Сильно лечит
pet.changeEnergy(-10); // Вызывает легкую сонливость
System.out.println("🧪 Питомцу влита лечебная микстура. Раны затягиваются, но он зевает...");
}
@Override
public String getActionName() { return "Лечебная диета"; }
}
 */