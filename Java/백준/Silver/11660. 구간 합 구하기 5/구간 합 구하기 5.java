import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int arrSize = Integer.parseInt(st.nextToken());
        int requestNum = Integer.parseInt(st.nextToken());
        long[][] arr = new long[arrSize][arrSize];
        long[][] sumArr = new long[arrSize+1][arrSize+1];
        sumArr[0][0] = 0L;
        for (int i = 0; i < arrSize; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < arrSize; j++) {
                arr[i][j] = Long.parseLong(st.nextToken());
                if (i == 0) {
                    sumArr[i+1][j+1] = sumArr[i+1][j] + arr[i][j];
                }
            }
            sumArr[i+1][1] = sumArr[i][1] + arr[i][0];
        }
        for (int i = 2; i < arrSize+1; i++) {
            for (int j = 2; j < arrSize+1; j++) {
                sumArr[i][j] = sumArr[i-1][j] + sumArr[i][j-1] - sumArr[i-1][j-1] + arr[i-1][j-1];
            }
        }
        for (int i = 0; i < requestNum; i++) {
            int[] start = new int[2]; int[] end = new int[2];
            st = new StringTokenizer(br.readLine());
            start[0] = Integer.parseInt(st.nextToken());
            start[1] = Integer.parseInt(st.nextToken());
            end[0] = Integer.parseInt(st.nextToken());
            end[1] = Integer.parseInt(st.nextToken());
            
            long answer = sumArr[end[0]][end[1]] 
                - sumArr[end[0]][start[1]-1] - sumArr[start[0]-1][end[1]]
                + sumArr[start[0]-1][start[1]-1];
            System.out.println(answer);
        }
    }
}