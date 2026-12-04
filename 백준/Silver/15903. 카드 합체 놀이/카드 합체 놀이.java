
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static StringTokenizer st;
    static int N, M;
    static PriorityQueue<Long> PQ;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        PQ = new PriorityQueue<>();
        st = new StringTokenizer(br.readLine());

        for(int i=0;i<N;i++) {
            PQ.offer(Long.parseLong(st.nextToken()));
        }

        for(int i=0;i<M;i++) {
            long a = PQ.poll();
            long b = PQ.poll();
            long c = a + b;
            PQ.offer(c);
            PQ.offer(c);
        }

        long answer = 0;
        for(long i : PQ) {
            answer += i;
        }

        System.out.println(answer);
    }

}