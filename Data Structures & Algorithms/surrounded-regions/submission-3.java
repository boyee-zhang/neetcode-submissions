class Solution {
    public void solve(char[][] board) {

        int m = board.length;
        int n = board[0].length;

        Deque<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[m][n];

        int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};

        // 1. Add all boundary O's

        // Left and right boundaries
        for (int i = 0; i < m; i++) {
            add(0, i, board, visited, q);
            add(n - 1, i, board, visited, q);
        }

        // Top and bottom boundaries
        for (int j = 0; j < n; j++) {
            add(j, 0, board, visited, q);
            add(j, m - 1, board, visited, q);
        }

        // 2. Multi-source BFS
        while (!q.isEmpty()) {

            int[] node = q.poll();

            int x = node[0];
            int y = node[1];

            for (int[] dir : dirs) {

                int nx = x + dir[0];
                int ny = y + dir[1];

                if (nx < 0 || ny < 0 || nx >= n || ny >= m) {
                    continue;
                }

                if (board[ny][nx] != 'O' || visited[ny][nx]) {
                    continue;
                }

                visited[ny][nx] = true;
                q.add(new int[]{nx, ny});
            }
        }

        // 3. Capture surrounded regions
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (board[i][j] == 'O' && !visited[i][j]) {
                    board[i][j] = 'X';
                }
            }
        }
    }

    private void add(int x, int y, char[][] board,
                     boolean[][] visited, Deque<int[]> q) {

        if (board[y][x] == 'O' && !visited[y][x]) {
            visited[y][x] = true;
            q.add(new int[]{x, y});
        }
    }
}