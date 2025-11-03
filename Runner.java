package org.example.algo.runner;
import org.example.algo.data.GraphLoader;
import org.example.algo.model.Graph;
import org.example.algo.scc.TarjanSCC;
import org.example.algo.topo.KahnTopo;
import org.example.algo.dagsp.DAGSP;
import org.example.algo.utils.Metrics;
import java.io.File;
import java.util.*;
public class Runner {
    public static void main(String[] args) throws Exception{
        File dir=new File("data");
        File[] files=dir.listFiles((d,n)->n.endsWith(".json"));
        if(files==null) return;
        Arrays.sort(files);
        for(File f: files){
            Graph g=GraphLoader.fromJson(f);
            Metrics m=new Metrics();
            m.startTimer();
            TarjanSCC t=new TarjanSCC(g,m);
            List<List<Integer>> comps=t.run();
            m.stopTimer();
            int C=comps.size();
            int[] compOf=new int[g.n];
            for(int i=0;i<C;i++) for(int v: comps.get(i)) compOf[v]=i;
            List<List<Integer>> cadj=new ArrayList<>();
            for(int i=0;i<C;i++) cadj.add(new ArrayList<>());
            Set<Long> used=new HashSet<>();
            for(org.example.algo.model.Edge e: g.edges){
                int a=compOf[e.u]; int b=compOf[e.v];
                if(a!=b){ long key=((long)a<<32)|b; if(!used.contains(key)){ cadj.get(a).add(b); used.add(key); } }
            }
            Metrics m2=new Metrics(); m2.startTimer();
            List<Integer> order=KahnTopo.topo(cadj,m2); m2.stopTimer();
            org.example.algo.model.Graph dag=new org.example.algo.model.Graph(C,true);
            Map<Long,Long> wmap=new HashMap<>();
            for(org.example.algo.model.Edge e: g.edges){
                int a=compOf[e.u]; int b=compOf[e.v];
                if(a!=b){ long key=((long)a<<32)|b; long w=wmap.getOrDefault(key,Long.MAX_VALUE/4); if(e.w<w) wmap.put(key,e.w); }
            }
            for(Map.Entry<Long,Long> en: wmap.entrySet()){
                int a=(int)(en.getKey()>>>32); int b=(int)(en.getKey().longValue()); dag.addEdge(a,b,en.getValue());
            }
            Metrics m3=new Metrics(); m3.startTimer();
            DAGSP dsp=new DAGSP(dag,m3);
            int scomp=compOf[g.source];
            List<Integer> topoOfDag=order;
            long[] dist=dsp.shortestFrom(scomp,topoOfDag);
            long[] longest=dsp.longestFrom(scomp,topoOfDag);
            m3.stopTimer();
            System.out.println("File: "+f.getName());
            System.out.println("n="+g.n+" m="+g.edges.size()+" scc_count="+C+" scc_sizes="+Arrays.toString(comps.stream().mapToInt(List::size).toArray()));
            System.out.println("SCC time (ns)="+m.elapsed()+" Topo time (ns)="+m2.elapsed()+" DAG-SP time (ns)="+m3.elapsed());
            System.out.println(m.toString()); System.out.println(m2.toString()); System.out.println(m3.toString());
        }
    }
}
