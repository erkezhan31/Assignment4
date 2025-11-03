package org.example.algo.topo;
import org.example.algo.utils.Metrics;
import java.util.*;
public class KahnTopo {
    public static List<Integer> topo(List<List<Integer>> adj,Metrics metrics){
        int n=adj.size();
        int[] indeg=new int[n];
        for(int u=0;u<n;u++) for(int v: adj.get(u)) indeg[v]++;
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<n;i++) if(indeg[i]==0) q.add(i);
        List<Integer> order=new ArrayList<>();
        while(!q.isEmpty()){
            int u=q.remove(); metrics.countKahnPop(); order.add(u);
            for(int v: adj.get(u)){ indeg[v]--; metrics.countKahnEdge(); if(indeg[v]==0){ q.add(v); metrics.countKahnPush(); } }
        }
        return order;
    }
}
