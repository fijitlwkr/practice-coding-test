import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        String[] line1 = br.readLine().split(" ");
//        int[] arr = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        StringTokenizer st = new StringTokenizer(br.readLine());

        int numLen = Integer.parseInt(st.nextToken());
        int window = Integer.parseInt(st.nextToken());
        Deque<Node> dq = new ArrayDeque<>();
        st = new StringTokenizer(br.readLine());
        StringBuilder answer = new StringBuilder("");
        for (int i = 0; i < numLen; i++) {
            int num = Integer.parseInt(st.nextToken());
            while (!dq.isEmpty() && dq != null && dq.peekLast().value >= num) {
                dq.pollLast();
            }
            Node newNode = new Node(i+1, num);
            dq.addLast(newNode);

            if (dq.peekLast().index - dq.peekFirst().index > window - 1) {
                dq.pollFirst();
            }
            answer.append(dq.peekFirst().value + " ");
        }
        System.out.println(answer.toString().trim());
    }


    static class Node {
        int index;
        int value;

        public Node(int index, int value) {
            this.index = index;
            this.value = value;
        }

        @Override
        public String toString() {
            return "Node{" +
                    "index=" + index +
                    ", value=" + value +
                    '}';
        }
    }
}
