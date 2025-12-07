package th.ac.kmutt.cpe.algorithm.thanaboon;

public class PQtest {
    public static void main(String[] args) {
        MyPQ<Integer> pq = new MyPQ<>();
        pq.insert(100);
        pq.insert(56);
        pq.insert(89);
        pq.insert(21);
        while(!pq.isEmpty()){
            int temp = pq.poll();
            System.out.println(temp);
        }
    }
}
