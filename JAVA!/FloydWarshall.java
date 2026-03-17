import java.util.Scanner;

public class FloydWarshall {
    static final int  INF = 9999;

    public void FloydWarshall(int[][] graph, int V) {


        for(int k = 0; k < V; k++) {
            for(int i = 0; i < V; i++) {
                for(int j = 0; j < V; j++) {
                    if(dist[i][k] + dist[k][j] < dist[i][j])
                }
            }
        }

    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);

        int[][] graph = {
            {0, 5, INF, 10},
            {INF, 0, 3, INF},
            {INF, INF, 0, 1},
            {INF, INF, INF, 0}
        };


        int V = graph.length;

        FloydWarshall fy = new FloydWarshall();
        fy.FloydWarshall(graph, V);
        
    }
}
