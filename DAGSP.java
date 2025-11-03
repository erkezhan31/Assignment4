package org.example.algo.dagsp;
import org.example.algo.model.Graph;
import org.example.algo.utils.Metrics;
import java.util.*;
public class DAGSP {
    private final Graph g;
    private final Metrics metrics;
    public DAGSP(Graph g,Metrics metrics){ this.g=g; this.metrics=metrics; }
    public long[] shortestFrom(int s,List<Integer> topoOrder){
        int n=g.n; long INF=Long.MAX_VALUE/4;
        long[] dist=new long[n]; Arrays.fill(dist,INF); dist[s]=0;
        for(int u: topoOrder){
            if(dist[u]==INF) continue;
            for(org.example.algo.model.Edge e: g.adjEdges.get(u)){
                metrics.countRelaxation();
                int v=e.v; long nd=dist[u]+e.w;
                if(nd<dist[v]) dist[v]=nd;
            }
        }
        return dist;
    }
    public long[] longestFrom(int s,List<Integer> topoOrder){
        int n=g.n; long NEG=Long.MIN_VALUE/4;
        long[] dp=new long[n]; Arrays.fill(dp,NEG); dp[s]=0;
        for(int u: topoOrder){
            if(dp[u]==NEG) continue;
            for(org.example.algo.model.Edge e: g.adjEdges.get(u)){
                metrics.countRelaxation();
                int v=e.v; long nv=dp[u]+e.w;
                if(nv>dp[v]) dp[v]=nv;
            }
        }
        return dp;
    }
    public List<Integer> reconstructShortest(int t,long[] dist,int source){
        List<Integer> path=new ArrayList<>();
        if(dist[t]==Long.MAX_VALUE/4) return path;
        Map<Integer,Integer> pred=new HashMap<>();
        for(int u=0;u<g.n;u++) for(org.example.algo.model.Edge e: g.adjEdges.get(u)){
            int v=e.v; if(dist[u]!=Long.MAX_VALUE/4 && dist[v]==dist[u]+e.w) pred.put(v,u);
        }
        Integer cur=t; while(cur!=null && cur!=source){ path.add(cur); cur=pred.get(cur); }
        if(cur==null) return new ArrayList<>();
        path.add(source); Collections.reverse(path); return path;
    }
}
