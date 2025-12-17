import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
import java.math.*;

public class Main {


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] answer = new int[n+1];
        int[] eachTime = new int[n+1];
        int[] inDegree = new int[n+1];
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n+1; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int i = 1; i < n+1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            eachTime[i] = Integer.parseInt(st.nextToken());
            int node = 0;
            int cnt = 0;
            node = Integer.parseInt(st.nextToken());
            while (node != -1) {
                cnt++;
                if (node > 0) adjList.get(node).add(i);
                node = Integer.parseInt(st.nextToken());
            }
            inDegree[i] = cnt;
        }

//        for (int i = 1; i < n+1; i++) {
//            System.out.println(adjList.get(i));
//        }

        for (int i = 1; i < n+1; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
//                System.out.println("큐 : " + queue.peek());
            }
        }
//        System.out.println("진입 차수 : " + Arrays.toString(inDegree));
        for (int i = 1; i < n+1; i++) {
            answer[i] += eachTime[i];
        }
//        System.out.println("==============");
        while (!queue.isEmpty()) {
            int curr = queue.poll();
//            System.out.println("curr : " + curr);
            for (int i : adjList.get(curr)) {
                inDegree[i]--;
//                System.out.println("[" + i + "] inDegree : " + inDegree[i]);
//                System.out.println("answer : " + Arrays.toString(answer));
                answer[i] = Math.max(answer[i], answer[curr] + eachTime[i]);
                if (inDegree[i] == 0) {
                    queue.add(i);
//                    System.out.println("adj 큐 : " + queue.toString());
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < n+1; i++) {
            sb.append(answer[i]).append("\n");
        }
        System.out.println(sb.toString());
    }
}
