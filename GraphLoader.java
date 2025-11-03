package org.example.algo.data;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.algo.model.Graph;
import java.io.File;
import java.util.List;
import java.util.Map;
public class GraphLoader {
    public static Graph fromJson(File f) throws Exception{
        ObjectMapper om=new ObjectMapper();
        Map<?,?> m=om.readValue(f,Map.class);
        int n=(Integer)m.get("n");
        boolean directed=(Boolean)m.getOrDefault("directed",true);
        Graph g=new Graph(n,directed);
        List<?> edges=(List<?>)m.get("edges");
        for(Object o: edges){
            Map<Object, ?> e= (Map<Object, ?>) o;
            int u=(Integer)e.get("u"); int v=(Integer)e.get("v");
            Number w=(Number)e.getOrDefault("w",1);
            g.addEdge(u,v,w.longValue());
        }
        Object s=m.get("source"); if(s!=null) g.source=((Number)s).intValue();
        Object wm=m.get("weight_model"); if(wm!=null) g.weightModel=wm.toString();
        return g;
    }
}
