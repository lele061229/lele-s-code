package Array;

import java.util.Arrays;

public class MyArrayList<T> {
    private Object[] data;
    private int size;
    private static final int INITIAL_CAPACITY = 10;
    public MyArrayList(){
        data=new Object[INITIAL_CAPACITY];
        size=0;
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size==0;
    }
    public void add(T element){
        if(size==data.length){
            grow();
        }
        data[size]=element;
    }
    private void grow(){
        int oldCapacity=data.length;
        int newCapacity=oldCapacity+(oldCapacity>>1);
        data= Arrays.copyOf(data,newCapacity);
    }

    public T get(int index){
        checkIndex(index);
        return (T)data[index];
    }

    private void checkIndex(int index){
        if(index<0||index>=size){
            throw new IndexOutOfBoundsException("Index"+index+",Size"+size);
        }
    }
    public T set(int index,T element){
        checkIndex(index);
        T old=(T)data[index];
        data[index]=element;
        return old;
    }
    public T remove(int index){
        checkIndex(index);
        T removed=(T)data[index];
        for(int i=index;i<size-1;i++){
            data[i]=data[i+1];
        }
        data[size-1]=null;
        size--;
        return removed;
    }
    public void add(int index,T element){
        checkIndexForAdd(index);
        if(size==data.length){
            grow();
        }
        for(int i=size;i>index;i--){
            data[i]=data[i-1];
        }
        data[index]=element;
        size++;

    }
    private void checkIndexForAdd(int index){
        if(index<0||index>size){
            throw new IndexOutOfBoundsException("Index"+index+",Size"+size);
        }
    }
    public static void main(String[] args){
        MyArrayList<Integer>list=new MyArrayList<>();
        for(int i=0;i<15;i++){
            list.add(i);
        }

    }



}
