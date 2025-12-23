import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[][] adj = new int[N+1][N+1];
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());
            adj[start][end] += weight;
        }

        PriorityQueue<Integer>[] dist = new PriorityQueue[N+1];
        // PriorityQueue의 생성자 함수의 두번째 인자는 Comparator이다. 이를 통해 우선순위의 기준을 설정할 수 있다!
        Comparator<Integer> cp = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 < o2 ? 1 : -1;
            }
        };
        // 최단 거리 배열의 각 크기를 K로 -> 아예 없는 것을 확인해야 하므로 우선순위큐만 0-based 인덱스 사용
        for (int i = 0; i <= N; i++) {  // 0부터 시작해야 함.
            dist[i] = new PriorityQueue<Integer>(K, cp);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(1, 0));
        dist[1].add(0);
        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            for (int adjNode = 1; adjNode <= N; adjNode++) {
                if (adj[curr.node][adjNode] != 0) {
                    if (dist[adjNode].size() < K) {
                        dist[adjNode].add(curr.cost + adj[curr.node][adjNode]);
                        pq.add(new Node(adjNode, curr.cost + adj[curr.node][adjNode]));
                    } else if (dist[adjNode].peek() > curr.cost + adj[curr.node][adjNode]) {
                        dist[adjNode].poll();
                        dist[adjNode].add(curr.cost + adj[curr.node][adjNode]);
                        pq.add(new Node(adjNode, curr.cost + adj[curr.node][adjNode]));
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            if (dist[i].size() == K) {
                sb.append(dist[i].peek()).append("\n");
            } else {
                sb.append("-1").append("\n");
            }
        }
        System.out.println(sb.toString());
    }
    static class Node implements Comparable<Node>{
        int node;
        int cost;
        Node(int node, int cost) {
            this.node = node;
            this.cost = cost;
        }
        @Override
        public int compareTo(Node node) {
            return this.cost < node.cost ? -1 : 1;
        }
    }
}
