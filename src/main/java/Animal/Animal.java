package Animal;

public abstract class Animal {
    protected int legs;

    protected Animal(int legs) {
        this.legs = legs;
    }
    abstract public void eat();
    public void walk(){
        System.out.println("用"+Animal.this.legs+"腿走路");
    }

}
