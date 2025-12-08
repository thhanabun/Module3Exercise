package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class MSTAlgo {
    public MSTAlgo(){};
    
    public int[][] Prim(int graph[][]){
        int n =graph[0].length;
        int [][]mst = new int[n][n];
        ArrayList<Integer> vT = new ArrayList<>();
        vT.add(0);
        for (int i = 1; i < n ; i++) {
            int minU = -1;
            int minV = -1;
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < vT.size() ; j++) {
                int cur = vT.get(j);
                for (int k = 0; k < n; k++) {
                    int temp = graph[cur][k];
                    if(min > temp && temp!= 0 && !vT.contains(k)){
                        min = temp;
                        minV = k;
                        minU = cur;
                    }
                }
            }
            vT.add(minV);
            mst[minU][minV] = min;
            mst[minV][minU] = min; 
        }
        return mst;
    }

    public class Edge implements Comparable<Edge>{
        int u;
        int v;
        int w;
        
        public Edge(int u ,int v ,int w){
            this.u = u;
            this.v = v;
            this.w = w;
        }

        public int compareTo(Edge o) {
            if(this.w >= o.w){
                return 1;
            }else{
                return -1;
            }
        }
        
        
    }

    public ArrayList<Edge> kruskal(int [][] graph){
        int n = graph[0].length;
        PriorityQueue<Edge> pq= new PriorityQueue<>();
        ArrayList<Edge> mst= new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if(graph[i][j]!=0){
                    pq.add(new Edge(i, j, graph[i][j]));
                }
            }
        }

        int count = 0;
        int []par = new int[n];

        for (int i = 0; i < par.length; i++) {
            par[i] = i;
        }

        while (count < n-1 ) {
            if(pq.isEmpty()){
                return null;
            }
            Edge curE = pq.poll();
            
            int curU = curE.u;
            int curV = curE.v;
            while(par[curU] != curU){
                curU = par[curU];
            }
            while(par[curV] != curV){
                curV = par[curV];
            }

            if(curU != curV){
                mst.add(curE);
                par[curU] = curV;
                count++;
            }
        }

        return mst; 
    }
}
