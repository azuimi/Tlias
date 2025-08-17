package org.talis.utils;

public class CurrentThread {
    public static final ThreadLocal<Integer> currentThreadId = new ThreadLocal<>();
    public static void set(Integer id){
        currentThreadId.set(id);
    }
    public static Integer getCurrentThreadId(){
        return currentThreadId.get();
    }
    public static void clear(){
        currentThreadId.remove();
    }
}
