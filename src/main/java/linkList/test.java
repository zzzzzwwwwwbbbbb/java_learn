package linkList;

import java.util.LinkedList;

public class test {

    public static void main(String[] args) throws InterruptedException {

        Mystack mystack = new Mystack();
        for (int i = 0 ; i<5;i++){
            mystack.push(new Hero("hero "+i));
        }
        System.out.println(mystack);
        Hero hero1 = mystack.peek();
        System.out.println(hero1);
        System.out.println(mystack);
        while (mystack.linkedList.size()>0){
            Hero hero = mystack.pull();
            System.out.println(hero);
            System.out.println(mystack);
        }

        }
    }
