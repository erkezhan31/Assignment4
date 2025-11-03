package org.example.algo.model;
import java.util.*;
public class Graph {
    public final int n;
    public final boolean directed;
    public final List<List<Integer>> adj;
    public final List<List<Edge>> adjEdges;
    public final List<Edge> edges;
    public int source;
    public String weightModel;
    public Graph(int n,boolean directed){
        this.n=n; this.directed=directed;
        adj=new ArrayList<>(); adjEdges=new ArrayList<>(); edges=new ArrayList<>();
        for(int i=0;i<n;i++){adj.add(new ArrayList<>()); adjEdges.add(new ArrayList<>());}
        source=0; weightModel="edge";
    }
    public void addEdge(int u,int v,long w){
        edges.add(new Edge(u,v,w));
        adj.get(u).add(v);
        adjEdges.get(u).add(new Edge(u,v,w));
        if(!directed){ adj.get(v).add(u); adjEdges.get(v).add(new Edge(v,u,w)); }
    }
}
