package LEARN.Hero;
 public class hero {
    String name;
    int hp;

    public void attackHero(hero h) throws EnemyHeroIsDeadException{
        if (h.hp == 0){
            throw new EnemyHeroIsDeadException(h.name+"已经死亡，不需要释放技能");
        }
    }

    class EnemyHeroIsDeadException extends Exception{
        public EnemyHeroIsDeadException() {
        }

        public EnemyHeroIsDeadException(String message) {
            super(message);
        }
    }
     public static void main(String[] args) {
         hero hero = new hero();
         hero.name = "garen";
         hero.hp = 100;

         LEARN.Hero.hero hero1 = new hero();
         hero1.name = "temoo";
         hero1.hp = 0 ;

         try {
             hero.attackHero(hero1);
         }catch (EnemyHeroIsDeadException e){
             System.out.println("具体原因"+e.getMessage());
             e.printStackTrace();
         }

     }
}
