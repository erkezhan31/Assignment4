package org.example.algo.utils;
public class Metrics {
    private long dfsVisits=0; private long dfsEdges=0; private long kahnPops=0; private long kahnPushes=0; private long kahnEdges=0; private long relaxations=0;
    private long start=0; private long end=0;
    public void startTimer(){ start=System.nanoTime(); }
    public void stopTimer(){ end=System.nanoTime(); }
    public long elapsed(){ return end-start; }
    public void countDfsVisit(){ dfsVisits++; }
    public void countDfsEdge(){ dfsEdges++; }
    public void countKahnPop(){ kahnPops++; }
    public void countKahnPush(){ kahnPushes++; }
    public void countKahnEdge(){ kahnEdges++; }
    public void countRelaxation(){ relaxations++; }
    public String toString(){ return String.format("time(ns)=%d, dfsVisits=%d, dfsEdges=%d, kahnPops=%d, kahnPushes=%d, kahnEdges=%d, relaxations=%d", elapsed(), dfsVisits, dfsEdges, kahnPops, kahnPushes, kahnEdges, relaxations); }
    public long getDfsVisits(){ return dfsVisits; }
    public long getDfsEdges(){ return dfsEdges; }
    public long getKahnPops(){ return kahnPops; }
    public long getKahnPushes(){ return kahnPushes; }
    public long getRelaxations(){ return relaxations; }
}
