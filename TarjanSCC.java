package org.example.algo.scc;
import org.example.algo.model.Graph;
import org.example.algo.utils.Metrics;
import java.util.*;
public class TarjanSCC {
    private final Graph g;
    private final int n;
    private int time;
    private final int[] disc;
    private final int[] low;
    private final boolean[] inStack;
    private final Deque<Integer> stack;
    private final List<List<Integer>> comps;
    private final Metrics metrics;
    public TarjanSCC(Graph g,Metrics metrics){
        this.g=g; this.n=g.n; this.metrics=metrics;
        time=0; disc=new int[n]; Arrays.fill(disc,-1); low=new int[n]; inStack=new boolean[n];
        stack=new ArrayDeque<>(); comps=new ArrayList<>();
    }
    public List<List<Integer>> run(){
        for(int i=0;i<n;i++) if(disc[i]==-1) dfs(i);
        return comps;
    }
    private void dfs(int u){
        disc[u]=low[u]=time++;
        stack.push(u); inStack[u]=true; metrics.countDfsVisit();
        for(int v: g.adj.get(u)){
            metrics.countDfsEdge();
            if(disc[v]==-1){ dfs(v); low[u]=Math.min(low[u], low[v]); }
            else if(inStack[v]) low[u]=Math.min(low[u], disc[v]);
        }
        if(low[u]==disc[u]){
            List<Integer> comp=new ArrayList<>();
            while(true){
                int w=stack.pop(); inStack[w]=false; comp.add(w);
                if(w==u) break;
            }
            comps.add(comp);
        }
    }
}
