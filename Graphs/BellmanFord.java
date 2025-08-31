
import java.util.ArrayList;

public class BellmanFord{ // performs V-1 times
    static class Edge{
        int src;
        int desc;
        int wt;

        public Edge(int s, int d, int w) {
            this.desc = d;
            this.src = s;
            this.wt = w;
        }
        
    }
    public static void insert(ArrayList<Edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, -4));

        graph[2].add(new Edge(2, 3, 2));

        graph[3].add(new Edge(3, 4, 4));

        graph[4].add(new Edge(4, 1, -1));


    }
    // bellmanford algo -> O(V*E) > Dijkstra but works for negative edge
    // Bellmanford does't work for graphs containing Negative Weight cycles

    public static void bellmanford(ArrayList<Edge> graph[], int src, int V){
        int dist[] = new int[V];
        for(int i=0; i<dist.length; i++){
            if(i!=src){
                dist[i] = Integer.MAX_VALUE;
            }
        }

        for(int k=0; k<V-1;k++){ // O(V) --> only for the outer loop
            // O(E) --> including both loops
            for(int i=0; i<V;i++){
                for(int j=0; j<graph[i].size();j++){
                    Edge e = graph[i].get(j);
                    int u = e.src;
                    int v = e.desc;
                    if(dist[u] != Integer.MAX_VALUE && dist[u]+e.wt<dist[v]){
                        dist[v] = dist[u] + e.wt;
                    }

                }
            }
        }
        // for detection of negative wt cycle
        for(int i=0; i<V;i++){
            for(int j=0; j<graph[i].size();j++){
                Edge e = graph[i].get(j);
                int u = e.src;
                int v = e.desc;
                if(dist[u] != Integer.MAX_VALUE && dist[u]+e.wt<dist[v]){
                    System.out.println("Contains Negative wt cycle");
                }

            }
        }
        for(int i=0; i<dist.length;i++){
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge> graph[] = new ArrayList[V];
        insert(graph);
        bellmanford(graph, 0, V);
    }
}