import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static StringTokenizer st;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        HashMap<String, Integer> map = new HashMap<>();
        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        for(int i=0;i<N;i++) {
            String word = br.readLine();
            if(word.length() < M) continue;
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        /**
         * 자주 나오는 단어일수록 앞에 배치한다.
         * 해당 단어의 길이가 길수록 앞에 배치한다.
         * 알파벳 사전 순으로 앞에 있는 단어일수록 앞에 배치한다
         */

        List<String> list = new ArrayList<>(map.keySet());
        list.sort((a, b) -> {

           if(map.get(a) == map.get(b)) {
               if (a.length() == b.length()) {
                   return a.compareTo(b);
               }
               return b.length() - a.length();
           }
           return map.get(b) - map.get(a);
        });

        StringBuilder sb = new StringBuilder();

        for(String word : list) {
            sb.append(word).append("\n");
        }
        System.out.println(sb.toString());
    }
}