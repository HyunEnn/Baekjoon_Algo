
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static class Point {
        int r, c, cnt;
        boolean can;
        Point(int r, int c, int cnt, boolean can) {
            this.r = r;
            this.c = c;
            this.cnt = cnt;
            this.can = can;
        }
    }
    static StringTokenizer st;
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    static int N, M ,T;
    static int[][] map;
    static boolean[][][] v;
    static int ans = Integer.MAX_VALUE;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        T = Integer.parseInt(st.nextToken());

        map = new int[N][M];
        v = new boolean[N][M][2];
        for(int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<M;j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        Queue<Point> Q = new ArrayDeque<>();
        Q.offer(new Point(0, 0, 0, false));
        while(!Q.isEmpty()) {
            Point p = Q.poll();
            // 종료 조건
            if(p.r == N-1 && p.c == M-1) {
                ans = Math.min(ans, p.cnt);
            }

            for(int k=0;k<4;k++) {
                int nr = p.r + dr[k];
                int nc = p.c + dc[k];
                if(!inRange(nr, nc)) continue; // 범위 안에 없으면 무시

                int go = p.can ? 1 : 0;

                if(v[nr][nc][go]) continue;

                if(map[nr][nc] == 0) { // 0이라면 이동 가능한 자리
                    Q.offer(new Point(nr, nc, p.cnt + 1, p.can));
                } else if(map[nr][nc] == 1 && p.can) { // 벽인데, 검을 들고 있다면
                    Q.offer(new Point(nr, nc, p.cnt + 1, true));
                } else if(map[nr][nc] == 2) { // 2면 검을 찾은 자리
//                    System.out.println("검을 찾았다. " + nr + " " + nc);
                    Q.offer(new Point(nr, nc, p.cnt + 1, true));
                }

                v[nr][nc][go] = true;
            }
        }

        if(ans > T) System.out.println("Fail");
        else System.out.println(ans);
        /**
         * 시작은 무조건 (0,0) 끝은 무조건 (N-1,M-1) 고정한다
         * 검을 먹으면, 무조건 벽을 부시고 진행할수있다. 판단 조건은, 끝에 도착헀을 때의 cnt 를 기준으로 최소값을 찾는다.
         * 다만, T 시간을 넘으면 무시하고 종료
         */
    }

    private static boolean inRange(int r, int c) {
        return r >= 0 && r < N && c >= 0 && c < M;
    }

}