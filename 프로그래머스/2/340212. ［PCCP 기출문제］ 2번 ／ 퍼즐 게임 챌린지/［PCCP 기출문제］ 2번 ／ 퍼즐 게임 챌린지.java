import java.util.*;

class Solution {
    static int max = 0;
    public int solution(int[] diffs, int[] times, long limit) {
        int answer = Integer.MAX_VALUE;
        for(int i=0;i<diffs.length;i++) {
            max = Math.max(max, diffs[i]);
        }
        
        int left = 1, right = max;
        while(left <= right) {
            int mid = (left + right) / 2;
            boolean check = solve(diffs, times, limit, mid);
            
            if(check) {
                answer = Math.min(answer, mid);
                System.out.println("현재 값: " + answer);
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        
        return answer;
    }
    
    public static boolean solve(int[] diffs, int[] times, long limit, int mid) {
        long time = 0;
        for(int i=0;i<diffs.length;i++) {
            if(i == 0) {
                if(diffs[i] > mid) time += times[i] * (diffs[i] - mid);
                else time += times[i];
            } 
            // diff 가 mid 보다 큰 경우, (이전 시간 + 현재 시간) * 2 + 현재 시간
            else {
                if(diffs[i] > mid) {
                    time += (times[i-1] + times[i]) * (diffs[i] - mid) + times[i];
                }
                // 아닌 경우는 그냥 시간만 추가
                else time += times[i];
            }
        }
        
        return limit >= time;
    }
}