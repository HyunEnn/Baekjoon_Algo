
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static StringTokenizer st;
    static char[][] tmp;
    static char[][] map;
    static char[][] ans;
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    static int R, C, N;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());

        map = new char[R][C];
        tmp = new char[R][C];
        ans = new char[R][C];

        for(int i=0;i<R;i++) {
            String line = br.readLine();
            for(int j=0;j<C;j++) {
                map[i][j] = line.charAt(j);
                ans[i][j] = map[i][j];
            }
        }

        int time = 1;
        int seq = 0;

        while(time <= N) {
            switch(seq) {
                case 0: time++; seq++;
                    break;
                case 1:
                    for(int i=0;i<R;i++) {
                        Arrays.fill(tmp[i], 'O');
                    }
                    time++; seq++;

                    for(int i=0;i<R;i++) {
                        for(int j=0;j<C;j++) {
                            ans[i][j] = tmp[i][j];
                        }
                    }

                    break;
                case 2:
                    bomb(); time++; seq = 1;
//                    printMap();
                    for(int i=0;i<R;i++) {
                        for(int j=0;j<C;j++) {
                            ans[i][j] = map[i][j];
                        }
                    }
                    break;
            }
        }

        printMap();
        /** 1. 초기 값이 주어짐
         *  2. 1초 동안은 아무것도 안함
         *  3. 다음 1초 동안은 온 맵에 폭탄 설치
         *  4. 1초가 지나면 3초 전에 설치한 폭탄이 폭파 ( 설치 기준 상하좌우 연쇄폭발 )
         *  5. 3,4 를 반복
         */

    }

    private static void printMap() {
        for(int i=0;i<R;i++) {
            for(int j=0;j<C;j++) {
                System.out.print(ans[i][j]);
            }
            System.out.println();
        }
    }

    private static boolean inRange(int r, int c) {
        return r >= 0 && r < R && c >= 0 && c < C;
    }

    private static void bomb() {
        for(int i=0;i<R;i++) {
            for(int j=0;j<C;j++) {
                if(map[i][j] == 'O') {
                    tmp[i][j] = '.';
                    for(int k=0;k<4;k++) {
                        int nr = i + dr[k];
                        int nc = j + dc[k];
                        if(!inRange(nr, nc)) continue;

                        tmp[nr][nc] = '.';
                    }
                }
            }
        }

        for(int i=0;i<R;i++) {
            for(int j=0;j<C;j++) {
                map[i][j] = tmp[i][j];
            }
        }
    }

}