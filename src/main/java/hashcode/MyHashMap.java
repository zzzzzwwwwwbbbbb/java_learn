package hashcode;

import com.sun.org.apache.xpath.internal.operations.Or;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class MyHashMap implements IHashMap{
    public  int size = 2000;
    public LinkedList<Entry> linkedList[];

    public MyHashMap() {
        linkedList = new LinkedList[size];
    }
    public MyHashMap(int size) {
        this.size = size;
        linkedList = new LinkedList[size];
    }
    @Override
    public void put(String key, Object value) {
        int code = string_hashcode.hashcode(key);
        if (linkedList[code] == null){
            linkedList[code] =new LinkedList<>();
        }
        Entry entry =new Entry(key,value);
        LinkedList<Entry> list =linkedList[code];
        for (Entry e:list) {
            if (e.key.equals(key)){
                e.value = value;
                break;
            }
        }
        linkedList[code].add(entry);

    }
    @Override
    public Object get(String key) {
        int code = string_hashcode.hashcode(key);
        if (linkedList[code] == null)return null;
        if (linkedList[code].size() ==1){
            return linkedList[code].getFirst();
        }else {
            for (Entry e : linkedList[code]){
                if (key.equals(e.key)){
                    return e.value;
                }
            }
        }
        return null;
    }
    //
    public LinkedList<Entry> getAll(String key){
        int code = string_hashcode.hashcode(key);
        return linkedList[code];
    }
    public void find(String str){

    }
}
