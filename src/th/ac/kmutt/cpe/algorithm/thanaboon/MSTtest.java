package th.ac.kmutt.cpe.algorithm.thanaboon;

import java.util.ArrayList;

import th.ac.kmutt.cpe.algorithm.thanaboon.MSTAlgo.Edge;

public class MSTtest {
    public static void main(String[] args) {
        MSTAlgo algo = new MSTAlgo();
        int [][] graph = {{0,5,7},{5,0,6},{7,6,0}};
        int [][] prim = algo.Prim(graph);
        System.out.println("prim");
        for (int i = 0; i < prim.length; i++) {
            for (int j = 0; j < prim.length; j++) {
                System.err.print( prim[i][j]+ " ");
            }
            System.out.println();
        }
       
        System.out.println("kruskal");
        ArrayList<Edge> kruskal = algo.kruskal(graph);
        for (Edge edge : kruskal) {
            System.out.println(edge.u + " " + edge.v + " " +edge.w);
        }
    }
}
