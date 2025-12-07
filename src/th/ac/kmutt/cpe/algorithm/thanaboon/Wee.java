package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.Scanner;

public class Wee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = (n*(n+1))/2;
        int mid = sum/2;
        boolean [] rl = new boolean[n];
        int cur = n;
        while (cur > 0 || mid > 0) {
            if(cur > mid || rl[cur-1]){
                cur=mid;
            }else{
                rl[cur-1] = true;
                mid -= cur;
                cur --;
            }
        }
        boolean st = rl[0];
        for (int i = 1; i <= n; i++) {
            if(rl[i-1] == st){
                System.out.printf("%d ",i);
            }
        }
        System.out.println();
        for (int i = 1; i <= n; i++) {
            if(rl[i-1] != st){
                System.out.printf("%d ",i);
            }
        }
        sc.close();        
    }
}
