package Animal;

public class Cat extends Animal implements Pet{
    String name;
    public Cat(String name) {
        super(4);
        this.name = name;
    }

    public Cat() {
        this(null);
    }

    @Override
    public void eat() {
        System.out.println(this.name+"小猫吃鱼");
    }

    @Override
    public void play() {
        System.out.println("小猫嗨皮");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }
}
