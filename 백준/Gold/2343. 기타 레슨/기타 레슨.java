
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static StringTokenizer st;
    static int N, M;
    static int[] arr;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        arr = new int[N];
        st = new StringTokenizer(br.readLine());

        int left = 1, right = 0;
        int answer = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            left = Math.max(left, arr[i]);
            right += arr[i];
        }

        while(left <= right) {
            int mid = (left + right) / 2;

            if(solve(mid)) {
                answer = Math.min(answer, mid);
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(answer);

    }

    private static boolean solve(int mid)
    {
        int ch = 0;
        int sum = 0;
        for(int i=0;i<arr.length;i++) {
            if(sum + arr[i] > mid) {
                ch++; sum = arr[i];
            } else {
                sum += arr[i];
            }
        }

        if(sum != 0) ch++;

        return ch <= M;
    }

}