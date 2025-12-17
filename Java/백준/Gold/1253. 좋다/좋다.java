import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        long numLen = Long.parseLong(br.readLine());
        int numLen = Integer.valueOf(br.readLine());
        LongStream longStream = Arrays.stream(br.readLine().split(" ")).mapToLong(Long::parseLong).sorted();
        long[] list = longStream.toArray();

        int answer = 0;

        for (int i = 0; i < numLen; i++) {
            int l = 0; int r = numLen - 1;
            while (l < r) {
                if (list[l] + list[r] > list[i]) {
                    r--;
                } else if (list[l] + list[r] < list[i]) {
                    l++;
                } else {
                    if (l != i && r != i) {
                        answer++;
                        break;
                    } else if (l == i) {
                        l++;
                    } else if (r == i) {
                        r--;
                    }
                }
            }
        }
        System.out.println(answer);
    }
}