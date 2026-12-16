
class Solution {
    public int minMoves(int[] start, int[] target) {
        int sr = start[0];
        int sc = start[1];
        int tr = target[0];
        int tc = target[1];

        if (sr < 8 && sc == tc && tr >= sr) {
            int moves = tr - sr;
            if (sr == 2 && moves >= 2) {
                moves--;
            }
            return moves;
        }

        int pawnMoves = 8 - sr;

        if (sr == 2) {
            pawnMoves--;
        }

        if (sr == 8) {
            pawnMoves = 0;
        }

        int ans = Integer.MAX_VALUE;

        for (int type = 0; type < 4; type++) {
            int d = getDistance(8, sc, tr, tc, type);

            if (d != Integer.MAX_VALUE) {
                ans = Math.min(ans, pawnMoves + d);
            }
        }

        return ans;
    }

    public int getDistance(int sr, int sc, int tr, int tc, int type) {
        int[][] dist = new int[9][9];

        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                dist[i][j] = -1;
            }
        }

        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

        int[] qr = new int[64];
        int[] qc = new int[64];

        int front = 0;
        int rear = 0;

        qr[rear] = sr;
        qc[rear++] = sc;

        dist[sr][sc] = 0;

        while (front < rear) {
            int r = qr[front];
            int c = qc[front++];

            if (r == tr && c == tc) {
                return dist[r][c];
            }

            if (type == 1) {
                int[] kr = {-2, -2, -1, -1, 1, 1, 2, 2};
                int[] kc = {-1, 1, -2, 2, -2, 2, -1, 1};

                for (int i = 0; i < 8; i++) {
                    int nr = r + kr[i];
                    int nc = c + kc[i];

                    if (nr >= 1 && nr <= 8 && nc >= 1 && nc <= 8
                        && dist[nr][nc] == -1) {
                        dist[nr][nc] = dist[r][c] + 1;
                        qr[rear] = nr;
                        qc[rear++] = nc;
                    }
                }
            } else {
                for (int i = 0; i < 8; i++) {
                    if (type == 0 && dr[i] != 0 && dc[i] != 0) {
                        continue;
                    }

                    if (type == 2 && (dr[i] == 0 || dc[i] == 0)) {
                        continue;
                    }

                    int nr = r + dr[i];
                    int nc = c + dc[i];

                    while (nr >= 1 && nr <= 8 && nc >= 1 && nc <= 8) {
                        if (dist[nr][nc] == -1) {
                            dist[nr][nc] = dist[r][c] + 1;
                            qr[rear] = nr;
                            qc[rear++] = nc;
                        }

                        nr += dr[i];
                        nc += dc[i];
                    }
                }
            }
        }

        return Integer.MAX_VALUE;
    }
}
