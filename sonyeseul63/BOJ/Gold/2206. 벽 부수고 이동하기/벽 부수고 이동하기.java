import java.io.*;
import java.util.*;

public class Main {
    static int[] dc = {-1, 1, 0, 0};
    static int[] dr = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];

        for (int i = 0; i < n; i++) {
            String str = br.readLine();
            for (int j = 0; j < m; j++) {
                map[i][j] = str.charAt(j) - '0';
            }
        }

        boolean[][][] visited = new boolean[n][m][2];
        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[]{0, 0, 0, 1});
        visited[0][0][0] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int c = cur[0];
            int r = cur[1];
            int broken = cur[2];
            int dist = cur[3];

            // 종료
            if (c == n - 1 && r == m - 1) {
                System.out.println(dist);
                return;
            }

            for (int d = 0; d < 4; d++) {
                int nc = c + dc[d];
                int nr = r + dr[d];

                if (nc < 0 || nc >= n || nr < 0 || nr >= m)
                    continue;

                // 빈칸
                if (map[nc][nr] == 0 && !visited[nc][nr][broken]) {
                    visited[nc][nr][broken] = true;
                    q.offer(new int[]{nc, nr, broken, dist + 1});
                }

                // 벽 & not broken
                else if (map[nc][nr] == 1 && broken == 0
                        && !visited[nc][nr][1]) {
                    visited[nc][nr][1] = true;
                    q.offer(new int[]{nc, nr, 1, dist + 1});
                }
            }
        }

        System.out.println(-1);
    }
}