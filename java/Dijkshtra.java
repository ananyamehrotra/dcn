import java.util.*;
class Dijkshtra{
        static final int INF=999;
        static void dijkstra(int[][] cost, int src, int n){
                int[] dist=new int[n];
                int[] prev=new int[n];
                boolean[] visited=new boolean[n];

                for(int i=0;i<n;i++){
                        dist[i]=cost[src][i];
                        prev[i]=(cost[src][i]!=INF&&i!=src)?src:-1;
                }
                dist[src]=0;
                visited[src]=true;
                for(int count=1;count<n;count++){
                        int u=-1, min=INF;
                        for(int i=0;i<n;i++){
                                if(!visited[i]&&dist[i]<min){
                                        min=dist[i];
                                        u=i;
                                }
                        }
                        if(u==-1)break;
                        visited[u]=true;

                        for(int v=0;v<n;v++){
                                if(!visited[v]&&cost[u][v]!=INF&&dist[v]>dist[u]+cost[u][v]){
                                        dist[v]=dist[u]+cost[u][v];
                                        prev[v]=u;
                                }
                        }
                }
                System.out.println("Vertex\tDistance");
                for(int i=0;i<n;i++){
                        if(i==src)continue;
                        if(dist[i]>=INF)System.out.println(i+"\tunreachable");
                        else
                                System.out.println(i+"\t"+dist[i]);
                }
        }
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of vertices: ");
        int n = sc.nextInt();

       int[][] cost = new int[n][n];
        System.out.println("Enter the cost adjacency matrix (999 for no edge):");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                cost[i][j] = sc.nextInt();

        System.out.print("Enter the source vertex (0 to " + (n - 1) + "): ");
        int src = sc.nextInt();

        dijkstra(cost, src, n);
        }
}
