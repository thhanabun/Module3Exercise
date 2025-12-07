package th.ac.kmutt.cpe.algorithm.thanaboon;

public class MyPair implements Comparable<MyPair>{
    char c;
    int freq;

    public MyPair(char c, int freq){
        this.c = c;
        this.freq = freq;
    }

    public int compareTo(MyPair o) {
        if(this.freq >= o.freq){
            return 1;
        }else{
            return -1;
        }
    }

    
}
