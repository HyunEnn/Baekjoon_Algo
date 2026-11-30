import java.util.*;

class Solution {
    static int[] times;
    public int solution(int[] players, int m, int k) {
        int answer = 0;
        int len = players.length;
        times = new int[len+1];
        for(int i=0;i<len;i++) {
            int av = m * times[i]; // 이용가능한 사람 수
            if(players[i] > av) {
                System.out.println(i + " , " + av);
                int mov = (players[i] - av) / m;
                // n * m <= x < (n + 1) * m
                
                for(int j=i;j<i+k;j++) {
                    if(j >= times.length) continue;
                    times[j] += mov;
                }
                answer += mov;
            }
        }
        return answer;
    }
}