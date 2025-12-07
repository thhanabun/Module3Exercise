package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.Scanner;

public class GrilledGoose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int [] arr = new int[n];
        boolean [] dp = new boolean[k+1];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = -1;
        dp[0] = true;
        for (int i = 0; i <= k; i++) {
            if(dp[i]){
                for (int j = 0; j < n; j++) {
                    if(i + arr[j] <= k){
                        dp[i+arr[j]] = true;
                    }
                }
            }else{
                ans = i;
            }
        }
        System.out.println(ans);
        sc.close();       
    }
}
