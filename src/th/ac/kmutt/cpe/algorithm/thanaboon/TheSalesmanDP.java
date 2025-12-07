package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TheSalesmanDP {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int p = sc.nextInt();
        n++;
        int [][] arr = new int[n][n];
        int [][] parent = new int[1 << n][n];
        int [][] dp = new int[1 << n][n];
        int count = 0;
        Map<String,Integer> country = new HashMap<>();
        Map<Integer,String> countryrev = new HashMap<>();
        for (int i = 0; i < p; i++) {
            int id1,id2;
            String cn1 = sc.next();
            if(!country.containsKey(cn1)){
                country.put(cn1, count);
                countryrev.put(count, cn1);
                id1 = count;
                count++;
            }else{
                id1 = country.get(cn1);
            }
            String cn2 = sc.next();
            if(!country.containsKey(cn2)){
                country.put(cn2, count);
                countryrev.put(count, cn2);
                id2 = count;
                count++;
            }else{
                id2 = country.get(cn2);
            }
            int price = sc.nextInt();
            arr[id1][id2] = price;
            arr[id2][id1] = price;
        }

        for(int mask=0; mask < (1<<n); mask++){
            for(int i=0; i<n; i++){
                dp[mask][i] = Integer.MIN_VALUE;
            }
        }

        dp[1 << 0][0] = 0;
        parent[1][0] = -1;

        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < n ; j++) {
                if(dp[i][j] == Integer.MIN_VALUE){
                    continue;
                }
                for(int v = 0; v < arr.length ;v++ ){
                    if((i & (1<<v)) != 0){
                        continue;
                    }
                    if(arr[j][v] == 0) {
                        continue;
                    }
                    int next = i | (1 << v);
                    dp[next][v] = Math.max(dp[next][v] ,dp[i][j] + arr[j][v]);
                    parent[next][v] = j;
                }
            }
        }        
        
        int ans = -1;

        int last = -1;
        for (int i = 1; i <  n; i++) {
            if(dp[(1<<n)-1][i] + arr[i][0] > ans){
                ans = dp[(1<<n)-1][i] + arr[i][0];
                last = i;
            }
        }

        ArrayList<Integer>path = new ArrayList<>();
        path.add(0);
        int cur = last;
        int curMask = (1 << n)-1;
        
        while(cur != -1){
            path.add(cur);
            int prev = parent[curMask][cur];
            curMask ^= (1<<cur);
            cur = prev;
        }

        for (int i = (path.size()-1) ; i >= 0; i--) {
            System.out.print(  countryrev.get(path.get(i)) +" ");
        }
        System.out.println();
        System.out.println(ans);



        sc.close();
    }
}
