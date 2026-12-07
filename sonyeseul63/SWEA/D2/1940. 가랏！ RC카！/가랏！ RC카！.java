import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder result = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= T; tc++) {
            int N = Integer.parseInt(br.readLine());
            int speed = 0;
            int distance = 0;

            for (int i = 0; i < N; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int command = Integer.parseInt(st.nextToken());

                if (command == 1) {
                    speed += Integer.parseInt(st.nextToken());
                } else if (command == 2) {
                    int deceleration = Integer.parseInt(st.nextToken());
                    speed = Math.max(0, speed - deceleration);
                }

                distance += speed;
            }

            result.append('#').append(tc).append(' ').append(distance).append('\n');
        }

        System.out.print(result);
    }
}