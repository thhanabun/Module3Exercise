package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DanceQueen {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Map<Character, Integer> Mp = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char cur = s.charAt(i);
            Mp.put(cur, Mp.getOrDefault(cur, 0) + 1);
        }

        MyPQ<MyPair> pq = new MyPQ<>();

        for (char c : Mp.keySet()) {
            pq.insert(new MyPair(c, Mp.get(c)));
        }

        MyPair prev = null;
        StringBuffer ans = new StringBuffer();
        boolean impossible = false;

        while (!pq.isEmpty()) {
            MyPair cur = pq.poll();

            if (prev != null && cur.c == prev.c) {
                if (pq.isEmpty()) {
                    impossible = true;
                    break;
                }

                MyPair nxt = pq.poll();
                ans.append(nxt.c);
                nxt.freq--;
                if (nxt.freq > 0) {
                    pq.insert(nxt);
                }
                pq.insert(cur);
                prev = nxt;
            } else {
                ans.append(cur.c);
                cur.freq--;
                if (cur.freq > 0) {
                    pq.insert(cur);
                }
                prev = cur;
            }
        }
        if (impossible) {
            System.out.println("Impossible");
        } else {
            System.out.println(ans.toString());
        }
        sc.close();
    }
}
