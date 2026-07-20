public interface PetObserver {
    void update(CyberPet pet);

    class HealthMonitor implements PetObserver {
        private static final int THRESHOLD = 30;

        @Override
        public void update(CyberPet pet) {
            if (pet.getSatiety() < THRESHOLD) {
                System.out.println("Сытость питомца критически низкая! (" + pet.getSatiety() + "%)");
            }
            if (pet.getHealth() < THRESHOLD) {
                System.out.println("Здоровье питомца критически низкое! (" + pet.getHealth() + "%)");
            }
        }
    }
}

/*
interface PetObserver {
void onStatusChanged(int health, int satiety, int energy);
}

class SmartMonitor implements PetObserver {
@Override
public void onStatusChanged(int health, int satiety, int energy) {
if (health <= 0) {
System.out.println("Слишко поздно...");
} else {
if (health < 30) {
System.out.println("Критический уровень здоровья...");
}
if (satiety < 30) {
System.out.println("Критический уровень сытости...");
}
if (energy < 30) {
System.out.println("Критический уровень энергии...");
}
}

}
}
 */
