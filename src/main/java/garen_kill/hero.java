package garen_kill;

public class hero {
    String name;
    public void kill(Mortal m ) {
        m.die();
    }
    public static void main(String[] args) {
        hero garen = new hero();
        garen.name = "盖伦";

        ADAPHero adapHero = new ADAPHero();
        ADHero adHero = new ADHero();
        APHero apHero = new APHero();

        garen.kill(adapHero);
        garen.kill(adHero);
        garen.kill(apHero);
    }
}
