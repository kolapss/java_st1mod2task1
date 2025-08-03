package task1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class MyArrayList<T>
{
    private static final int INITIAL_CAPACITY = 16;
    private int size=0;
    private Object[] data;
    public MyArrayList() {
        data = new Object[INITIAL_CAPACITY];
    }

    public boolean add(T e) {
        checkCapacity();
        data[size++]=e;
        return true;
    }

    private void checkCapacity() {
        if (size == data.length) {
            int newCapacity = data.length * 2;
            data = Arrays.copyOf(data, newCapacity);
        }
    }

    public T get(int index) {
        checkIndex(index);
        return (T) data[index];
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    public int size() {
        return size;
    }

    public T remove(int index) {
        checkIndex(index);
        T removed = (T) data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
        return removed;
    }

    public void addAll(MyArrayList<? extends T> c) {
        for (int i = 0; i < c.size(); i++) {
            add(c.get(i));
        }
    }
}
