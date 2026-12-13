import java.util.*;
class bellmanford1{
        static final int INF=999;
        public static void bellmanFord(int[][] cost, int src, int n){
                int[] dist=new int[n];
                int[] prev=new int[n];

                for(int i=0;i<n;i++){
                        dist[i]=INF;
                        prev[i]=-1;
                }
                dist[src]=0;
                for(int k=1;k<n;k++){
                        for(int i=0;i<n;i++){
                                for(int j=0;j<n;j++){
                                        if(i!=j&&cost[i][j]!=INF&&dist[i]!=INF&&dist[j]>dist[i]+cost[i][j]){
                                                dist[j]=dist[i]+cost[i][j];
                                                prev[j]=i;
                                        }
                                }
                        }
                }
                for(int i=0;i<n;i++){
                                for(int j=0;j<n;j++){
                                        if(i!=j&&cost[i][j]!=INF&&dist[i]!=INF&&dist[j]>dist[i]+cost[i][j]){
                                                System.out.println("negative cycle");
                                                return;}}}
                System.out.println("Shortest distances:");
                System.out.println("VERTEX\tDISTANCE\tPATH");
                for(int i=0;i<n;i++){
                        if(i==src)continue;
                        if(dist[i]==INF)System.out.println(i+"\tunreachable");
                        else System.out.println(i+"\t"+dist[i]+"\t\t"+path(prev,i));
                }
        }
        public static String path(int[] prev, int i){
                if(prev[i]==-1)return String.valueOf(i);
                return path(prev,prev[i])+"->"+i;
        }
        public static void main(String[] args){
                 Scanner sc=new Scanner(System.in);
                System.out.println("Enter the no of vertices: ");
                int n=sc.nextInt();
                int[][] cost=new int[n][n];
                System.out.println("Enter the cost matrix (999 for no edge): ");
                for(int i=0;i<n;i++)
                        for(int j=0;j<n;j++)
                                cost[i][j]=sc.nextInt();
                System.out.println("Enter the source vertex: ");
                int src=sc.nextInt();
                bellmanFord(cost,src,n);
        }
}
