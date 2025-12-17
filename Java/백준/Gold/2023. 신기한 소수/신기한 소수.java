import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    private static Stack<Integer> stack = new Stack<>();
    private static int power = 0;
    private static StringBuilder sb = new StringBuilder("");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        power = (int) Math.pow(10, N);

        dfsTheNums(2);
        dfsTheNums(3);
        dfsTheNums(5);
        dfsTheNums(7);

        sb.setLength(sb.length() - 1);
        System.out.println(sb.toString());
    }

    private static boolean isPrime(int num) {
        for (int i = 2; i*i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    private static void dfsTheNums(int start) {
        stack.push(start);
        ArrayList<Integer> theNums = new ArrayList<>();
        int curr = 0;
        while (!stack.isEmpty()) {
            curr = stack.pop();
            if (curr > power) {
                continue;
            }
            if (curr > (power / 10)) {
                theNums.add(curr);
            }
            for (int i = 9; i >=1; i--) {
                int check = curr * 10 + i;
                if (isPrime(check)) {
                    stack.push(check);
                }
            }
        }
        for (Integer num : theNums) {
//            System.out.println(num);
            sb.append(num).append("\n");
        }
        stack.clear();
    }
}
