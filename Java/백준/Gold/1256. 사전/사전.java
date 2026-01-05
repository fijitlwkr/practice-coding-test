import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        long K = sc.nextLong();

        long[][] Dim = new long[201][201]; // N+M 차원 -> 정적으로 할당하기 위해 최대 값으로 할당
        Dim[0][0] = 1;
        for (int i = 1; i <= 200; i++) {
            for (int j = 0; j <= 200; j++) {
                if (j == 0 || j == i) {
                    Dim[i][j] = 1;
                } else {
                    Dim[i][j] = Dim[i-1][j] + Dim[i-1][j-1];
                    if (Dim[i][j] > 1000000000) { Dim[i][j] = 1000000001; }
                }
            }
        }
        if (K > Dim[N+M][M]) {
            System.out.println("-1");
        } else {
            while (N != 0 || M != 0) {
                if (Dim[N+M-1][M] >= K) {
                    System.out.print("a");
                    N--;
                } else {
                    System.out.print("z");
                    K = K - Dim[N+M-1][M];
                    M--;
                }
            }
        }
    }
}
