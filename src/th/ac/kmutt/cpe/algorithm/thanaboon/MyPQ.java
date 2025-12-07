package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.ArrayList;
import java.util.Collections;

public class MyPQ<T extends Comparable<T>> {
    ArrayList<T> arr;
    public MyPQ(){
        this.arr = new ArrayList<>();
    }

    public void insert(T n){
        arr.add(n);
        int cur = arr.size();
        while(cur > 1){
            int st = cur/2;
            if(arr.get(cur-1).compareTo(arr.get(st-1)) > 0 ){
                Collections.swap(arr, cur-1 , st-1);
                cur = st;
            }else{
                break;
            }
        }
    }

    public T poll(){
        if(arr.isEmpty()){
            return null;
        }

        int sz = arr.size();
        Collections.swap(arr, 0, sz-1);
        T temp = arr.removeLast();
        sz--;
        
        int cur = 0;
        while(true){
            int l = cur*2 + 1;
            int r = cur*2 + 2;
            
            if(l >= sz){
                break;
            }

            int sel = l;
            if(r < sz && arr.get(r).compareTo(arr.get(l))> 0){
                sel = r;
            }

            if(arr.get(cur).compareTo(arr.get(sel)) > 0){
                break; 
            }

            Collections.swap(arr, cur, sel);
            cur = sel; 
        }
        return temp;
    }

    public boolean isEmpty(){
        if(arr.size() == 0){
            return true;
        }else{
            return false;
        }
    }
}
