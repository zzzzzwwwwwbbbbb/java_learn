package Thread.HeroThread;

public class Hero {
    public String name;
    public float hp;
    public int damage;
    int max_hp = 1000;
    public void attackHero(Hero hero){
        /*try {
            Thread.sleep(1000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }*/
        hero.hp -=damage;
        System.out.format("%s正在攻击%s,%s的血量为%.0f%n",this.name,hero.name,hero.name,hero.hp);
        if (hero.isdead()){
            System.out.println(hero.name+"死亡");
        }
    }
    public synchronized void recover() throws InterruptedException {
        if (this.hp >=max_hp){
            this.wait();
        }
        this.hp+=1;
        System.out.printf("血量为%.0f%n",this.hp);
    }
    public synchronized void hurt(){
        if (this.hp>0&&this.hp<=max_hp) {
            this.hp -= 1;
            System.out.printf("血量为%.0f%n",this.hp);
            this.notify();
        }
    }
    public boolean isdead(){
        return 0>=hp?true:false;
    }
}
