package Node.Generic;

import stream.Buffered;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MyNode<T extends Comparable<T>> {
    public MyNode<T> RightNode;
    public MyNode<T> LeftNode;
    public T value;


    public void add(T t){
        if (value == null){
            value = t;
        }else {
            if (t.compareTo(value)<=0){
                if (LeftNode ==null){
                    LeftNode = new MyNode<>();
                }
                LeftNode.add(t);
            }else {
                if (RightNode == null){
                    RightNode = new MyNode<>();
                }
                RightNode.add(t);
            }
        }
    }
    public List<T> values(){
        List<T> values = new ArrayList<>();
        if (LeftNode != null)
            values.addAll(LeftNode.values());
        values.add(value);
        if (RightNode != null)
            values.addAll(RightNode.values());
        return values;
    }
}
