package Thread.thread_stack;

import linkList.Hero;
import linkList.Stack;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class mystack  {
    LinkedList<Character> linkedList = new LinkedList<>();
    List<Character> linkedList1 = Collections.synchronizedList(linkedList);
    public void push(char c) throws InterruptedException {
        if (linkedList1.size()>=200){
            this.wait();
        }
        linkedList1.add(linkedList1.size()-1,c);
    }

    public char pull() throws InterruptedException {
        if (linkedList1.size() ==0){
            this.wait();
        }
        linkedList1.get(linkedList1.size()-1);
        linkedList1.remove(linkedList1.size()-1);
        return linkedList1.get(linkedList1.size()-1);
    }

    public char peek() {
        return linkedList1.get(linkedList1.size()-1);
    }
}
