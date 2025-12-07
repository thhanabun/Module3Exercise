package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.ArrayList;

public class TheSalesman {
    
    static int mx = -1;

    static ArrayList<Integer> ansPath = new ArrayList<>();

    public static boolean allVisited(boolean [] isVisited){
        for (int i = 0; i < isVisited.length; i++) {
            if(!isVisited[i]){
                return false;
            }
        }
        return true;
    }

    public static void solve(int [][] cost,boolean [] isVisited, ArrayList<Integer> path,int curVal,int cur,int st){
        if(allVisited(isVisited)){
            if(cost[cur][st] > 0){
                int score = curVal + cost[cur][st];
                if(score > mx){
                    ansPath = new ArrayList<>(path);
                    ansPath.add(st);
                    mx = score;
                }
            }
        }
        
        for (int i = 0; i < isVisited.length ; i++) {
            if(!isVisited[i] && cost[cur][i] > 0){
                isVisited[i] = true;
                path.add(i);
                solve(cost, isVisited, path, curVal+cost[i][cur], i, st);
                isVisited[i] = false;
                path.removeLast();
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int p = sc.nextInt();
        int [][] arr = new int[n+1][n+1];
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
        boolean [] isVisited = new boolean[n+1];
        isVisited[0] = true;

        ArrayList<Integer> path = new ArrayList<>();
        path.add(0);
        solve(arr, isVisited, path,0, 0, 0);
        for (int i = 0; i < ansPath.size() ; i++) {
            int temp = ansPath.get(i);
            System.out.printf("%s ", countryrev.get(temp));
        }
        System.out.println();
        System.out.println(mx);
 
        sc.close();
    }
}
