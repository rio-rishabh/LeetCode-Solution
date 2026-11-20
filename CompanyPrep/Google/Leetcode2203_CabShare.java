package CompanyPrep.Google;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayDeque;
import java.util.Queue;


public class Leetcode2203_CabShare {
    public static void main(String args[]){
        int n = 6;
        int edges[][] = {{0, 2}, {1, 2}, {2, 3}, {3, 5},
        {0, 4}, {4, 5}};
        int A= 0;
        int B = 1;
        int D = 5;
        System.out.println("Answer: " + minCabShareEdges(n, edges, A, B, D) + "(Expected : 4)");
    }

    public static int minCabShareEdges(int n, int edges[][], int A, int B, int D) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <=n ; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge: edges){
            int u = edge[0], v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        int distA[] = bfs(n, graph, A);
        int distB[] = bfs(n, graph, B);
        int distD[] = bfs(n, graph, D);
        int ans = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            if(distA[i] != Integer.MAX_VALUE && distB[i] != Integer.MAX_VALUE && distD[i] != Integer.MAX_VALUE){
                ans = Math.min(ans, distA[i] + distB[i] + distD[i]);
            }
        }
        return ans == Integer.MAX_VALUE ? -1: ans;
    }

    private static int[] bfs  (int n, List<List<Integer>> graph, int start){
        int dist[] = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0; // must set before BFS, else MAX + 1 overflows to a negative
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);

        while(!queue.isEmpty()){
            int u = queue.poll();
            for(int v : graph.get(u)){
                if(dist[v] == Integer.MAX_VALUE){
                    dist[v] = dist[u] + 1;
                    queue.offer(v);
                }
            }
        }
        return dist;
    }
}
