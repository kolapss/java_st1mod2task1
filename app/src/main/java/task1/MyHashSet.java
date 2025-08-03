package task1;

import java.util.HashMap;

public class MyHashSet<T>{
    HashMap<T,Object> map;

    static final Object DUMMY = new Object();

    public boolean add(T a) {
        return map.put(a, DUMMY)==null;
    }

    public boolean remove(Object r) {
        return map.remove(r)== DUMMY;
    }

}
