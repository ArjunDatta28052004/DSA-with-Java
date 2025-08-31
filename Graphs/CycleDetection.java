
import java.util.ArrayList;

public class CycleDetection{
    static class Edge{
        int src;
        int desc;
        public Edge(int s, int d){
            this.src = s;
            this.desc = d;
        }
    }

    public static void insert(ArrayList<Edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<Edge>();    
        }
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 0));


    }
    // for directed graph
    public static boolean cycleDetectionDirected(ArrayList<Edge> graph[], boolean vis[], int curr, boolean recStack[]){
        vis[curr] = true;
        recStack[curr] = true;
        for(int i=0; i<graph[curr].size(); i++){
            Edge r = graph[curr].get(i);
            if(recStack[r.desc] == true){
                return true;
            }
            else if(vis[r.desc] == false){
                if(cycleDetectionDirected(graph, vis, r.desc, recStack)){
                    return true;
                }
            }
        }
        recStack[curr] = false;
        return false;
    }

    // for undirected graph
    public static boolean cycleDetectionUndirected(ArrayList<Edge> graph[], boolean vis[] ,int curr, int par){
        vis[curr] = true;
        for(int i=0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(vis[e.desc] && e.desc!= par){
                return true;
            }
            else if(!vis[e.desc]){
                if(cycleDetectionUndirected(graph, vis, e.desc, curr)){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int V= 4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        insert(graph);
        boolean vis[] = new boolean[V];
        boolean recStack[] = new boolean[V];
        for(int i=0; i<V; i++){ // for disconnected graph
            if(!vis[i]){
                System.out.println(cycleDetectionDirected(graph, vis, 0, recStack));
            }
        }
        System.out.println();
    }
}