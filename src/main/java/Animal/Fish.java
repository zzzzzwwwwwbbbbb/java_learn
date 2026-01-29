package Animal;

public class Fish extends Animal implements Pet{

    private String name;
    @Override
    public void eat() {
        System.out.println(name+"吃虾米");
    }

    @Override
    public void play() {
        System.out.println(name+"游泳");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void walk() {
        System.out.println("鱼没有退，走个蛋");
    }

    public Fish() {
        super(0);
    }
}
