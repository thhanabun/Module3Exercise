package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.ArrayList;

public class AlgoDP {
    
    public AlgoDP(){

    }

    public int coinRow(ArrayList<Integer> arr){
        int n = arr.size();
        if(n == 0){
            return -1;
        }
        int [] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = arr.get(0);
        for (int i = 2; i <= n ; i++) {
            dp[i] = Math.max(dp[i-1], dp[i-2] + arr.get(i-1));
        }
        return dp[n];
    }

    public int changeMaking(ArrayList<Integer> D , int n){
        int [] dp = new int[n+1];
        dp[0] = 0;

        for (int i = 1; i < dp.length; i++) {
            dp[i] = Integer.MAX_VALUE;
            for(int j=0;j <D.size() ; j++ ){
                if(D.get(j) <= i  && dp[i-D.get(j)]!= Integer.MAX_VALUE ){
                    dp[i] = Math.min(dp[i-D.get(j)]+1,dp[i]);
                }
            }
        }
        return dp[n];
    }

    public int robotCoin(ArrayList<ArrayList<Integer>> mt){
        int row = mt.size();
        int col = mt.get(0).size();
        int [][] dp = new int[row][col];
        
        dp[0][0] = mt.get(0).get(0);
        for(int j = 1; j < col ; j++){
            dp[0][j] = dp[0][j-1] + mt.get(0).get(j);
        }

        for (int i = 1; i < row; i++) {
            dp[i][0] = dp[i-1][0] + mt.get(i).get(0);
            for (int j = 1; j < col; j++) {
                dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]) + mt.get(i).get(j);
            }
        }

        return dp[row-1][col-1];
    } 

    public int knapsack(ArrayList<Integer> val,ArrayList<Integer> w,int cap){
        int [][] dp = new int[val.size()][cap+1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                dp[i][j] = Integer.MIN_VALUE;
            }
        }
        return knapsackUtil(val, w, dp, val.size()-1, cap);
    }

    public int knapsackUtil(ArrayList<Integer> val,ArrayList<Integer> w,int [][] dp, int curI , int curW){
        if(curI < 0 || curW ==0){
            return 0;
        }

        if(dp[curI][curW] != Integer.MIN_VALUE){
            return dp[curI][curW];
        }

        int curVal;
        if(curW < w.get(curI)){
            curVal = knapsackUtil(val, w, dp, curI-1, curW);
        }else{
            curVal = Math.max(knapsackUtil(val, w, dp, curI-1, curW),knapsackUtil(val, w, dp, curI-1, curW - w.get(curI))+val.get(curI));
        }
        dp[curI][curW] = curVal;
         
        return dp[curI][curW];
    }


}
