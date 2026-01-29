package abs;

import garen_kill.Mortal;

public class LifePotion extends item{

    @Override
    public boolean disposable() {
        return true;
    }

    public static void main(String[] args) {
        LifePotion l  = new LifePotion();
        System.out.println(l.disposable());
    }

}
