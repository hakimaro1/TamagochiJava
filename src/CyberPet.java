import java.util.ArrayList;
import java.util.List;

public class CyberPet {
    public enum Type {
        CAT("кот"),
        DOG("собака");

        private final String label;

        Type(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    private final String name;
    private final Type type;
    private final String color;
    private final String character;

    private int satiety;
    private int health;
    private int energy;

    private final List<PetObserver> observers = new ArrayList<>();

    private CyberPet(Builder builder) {
        this.name = builder.name;
        this.type = builder.type;
        this.color = builder.color;
        this.character = builder.character;
        this.satiety = 70;
        this.health = 80;
        this.energy = 70;
    }

    public void attach(PetObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (PetObserver observer : observers) {
            observer.update(this);
        }
    }

    public void changeSatiety(int delta) {
        satiety = clamp(satiety + delta);
        notifyObservers();
    }

    public void changeHealth(int delta) {
        health = clamp(health + delta);
        notifyObservers();
    }

    public void changeEnergy(int delta) {
        energy = clamp(energy + delta);
        notifyObservers();
    }

    public void play() {
        changeEnergy(-10);
        changeSatiety(-5);
        System.out.println(name + " играет и веселится!");
    }

    public void tick() {
        changeSatiety(-3);
        changeEnergy(-2);
        System.out.println("Прошло время... показатели немного упали.");
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }

    public String getName() { return name; }
    public Type getType() { return type; }
    public String getColor() { return color; }
    public String getCharacter() { return character; }
    public int getSatiety() { return satiety; }
    public int getHealth() { return health; }
    public int getEnergy() { return energy; }

    @Override
    public String toString() {
        return String.format(
                "%s [%s, цвет: %s, характер: %s] | сытость: %d%% | здоровье: %d%% | энергия: %d%%",
                name, type.getLabel(), color, character, satiety, health, energy
        );
    }

    public static class Builder {
        private final String name;
        private Type type = Type.CAT;
        private String color = "рыжий";
        private String character = "дружелюбный";

        public Builder(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Имя питомца обязательно");
            }
            this.name = name;
        }

        public Builder type(Type type) {
            this.type = type;
            return this;
        }

        public Builder color(String color) {
            this.color = color;
            return this;
        }

        public Builder character(String character) {
            this.character = character;
            return this;
        }

        public CyberPet build() {
            return new CyberPet(this);
        }
    }
}

/*

import java.util.ArrayList;
import java.util.List;

public class CyberPet {
private final String name;
private final String type;

private int heath = 100;
private int satiety = 80; // сытость
private int energy = 70;

private CareStrategy careStrategy;

private final List<PetObserver> observers = new ArrayList<>();

private CyberPet(Builder builder) {
this.name = builder.name;
this.type = builder.type;
this.careStrategy = builder.careStrategy;
}

public void addObserver(PetObserver observer) {
observers.add(observer);
}

public void setCareStrategy(CareStrategy strategy) {
this.careStrategy = strategy;
System.out.println("Стратегия ухода изменена на: " + strategy.getActionName());
}

public void performCare() {
careStrategy.execute(this);
notifyObservers();
}

public void sleep() {
System.out.println("\uD83D\uDCA4 \" + name + \" сладко засыпает в своей лежанке...");
}

public void play() {
System.out.println("Вы весело играете с " + name + "!");
changeEnergy(-30);
changeSatiety(-15);
changeHealth(10);
notifyObservers();
}

public void changeHealth (int amount) {
heath = Math.max(0, Math.min(100, heath + amount));
}

public void changeSatiety (int amount) {
heath = Math.max(0, Math.min(100, heath + amount));
}

public void changeEnergy (int amount) {
heath = Math.max(0, Math.min(100, heath + amount));
}

private void notifyObservers() {
for (PetObserver o : observers) {
o.onStatusChanged(heath, satiety, energy);
}
}

public void drawPet() {
if (type.equalsIgnoreCase("кот")) {
System.out.println(" /\\_/\\ ");
System.out.println(" ( o.o ) ");
System.out.println(" > ^ < ");
} else if (type.equalsIgnoreCase("собака")) {
System.out.println(" __ ");
System.out.println("o'( o_o ) ");
System.out.println(" ( ) ");
System.out.println(" `\"--\"` ");
} else {
System.out.println(" 👾 [Неизвестный мутант] ");
}
}

public boolean isAlive() {
return heath > 0;
}

public String getName() {
return name;
}

public String getType() {
return type;
}

public int getHealth() {
return heath;
}

public int getSatiety() {
return satiety;
}

public int getEnergy() {
return energy;
}

public static class Builder {
private String name = "Без имени";
private String type = "Кот";
private CareStrategy careStrategy = new StandardFood();

public Builder setPetName(String name) {
this.name = name;
return this;
}

public Builder setPetType(String type) {
this.type = type;
return this;
}

public Builder setCareStrategy(CareStrategy strategy) {
this.careStrategy = strategy;
return this;
}

public CyberPet build() {
return new CyberPet(this);
}

}



}
 */
