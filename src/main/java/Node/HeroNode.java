package Node;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class HeroNode {
    public HeroNode LeftNode;
    public HeroNode RightNode;
    public Object value;
    private Hero hero;
    public void add(Hero hero){
        if (this.hero == null){
            this.hero =hero;
        }else {
            if (hero.hp<=this.hero.hp){
                if (LeftNode == null) {
                    LeftNode = new HeroNode();
                }
                    LeftNode.add(hero);
            }else {
                if (RightNode == null) {
                    RightNode = new HeroNode();
                }
                    RightNode.add(hero);
            }
        }
    }
    public List<Hero> list() {
        List<Hero> arrayList = new ArrayList<>();
        if (LeftNode != null)
            arrayList.addAll(LeftNode.list());

        arrayList.add(this.hero);

        if (RightNode != null)
            arrayList.addAll(RightNode.list());

        return arrayList;
    }
    void LastNode(){
        if (this.hero ==null)
            return;
        if (this.RightNode !=null){
            this.RightNode.LastNode();
        }
        System.out.println(this.hero.toString());
        if (this.LeftNode !=null){
            this.LeftNode.LastNode();
        }
    }
    void add(Object add_v){
        if (value == null){
            return;
        }else {
            if ((Integer)add_v<=(Integer) value){
                if (LeftNode !=null)
            LeftNode.add(add_v);
            }else {
                if (RightNode !=null)
                    RightNode.add(add_v);
            }
        }
    }
}
