class Solution {
    boolean[][] visited;
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        visited = new boolean [m][n];

        for(int i = 0; i < m; i ++)
        {
            for(int j = 0; j < n; j ++)
            {
                if(dfs(board,j,i,word,0))
                {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean dfs(char[][] board, int x, int y, String word, int index)
    {   
        if(index == word.length())
        {
            return true;
        }

        if(x < 0 || y < 0 || x >= board[0].length || y >= board.length || visited[y][x])
        {
            return false;
        }

        if(board[y][x] != word.charAt(index)){
            return false;
        }

        visited[y][x] = true;
        boolean up = dfs(board,x, y - 1,word,index + 1);
        boolean down = dfs(board,x,y + 1,word,index + 1);
        boolean left = dfs(board,x - 1, y, word, index + 1);
        boolean right = dfs(board,x + 1,y, word, index + 1);

        visited[y][x] = false;
        return up || down || left || right;
    }
}
