class Solution {
    public int numIslands(char[][] grid) {
        
        int count = 0;

        for(int i = 0; i < grid.length; i ++)
        {
            for(int j = 0; j < grid[0].length; j ++)
            {
                if(grid[i][j] == '1')
                {
                    dfs(grid,j,i);
                    count ++;
                }
            }
        }

        return count;
    }

    public void dfs(char[][] grid,int x ,int y)
    {
        if(x < 0 || y < 0 || x >= grid[0].length || y >= grid.length || grid[y][x] != '1')
        {
            return;
        }

        grid[y][x] = '0';
        dfs(grid,x + 1, y);
        dfs(grid,x - 1, y);
        dfs(grid,x, y + 1);
        dfs(grid,x, y - 1);
    }
}
