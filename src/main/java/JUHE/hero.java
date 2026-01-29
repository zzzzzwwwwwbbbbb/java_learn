package JUHE;

public class hero {
    String name;
    int hp;
    int damage;

    public hero(String name, int hp, int damage) {
        this.name = name;
        this.hp = hp;
        this.damage = damage;
    }

    public hero() {
    }

    @Override
    public String toString() {
        return "hero{" +
                "name='" + name + '\'' +
                ", hp=" + hp +
                ", damage=" + damage +
                '}';
    }
}
