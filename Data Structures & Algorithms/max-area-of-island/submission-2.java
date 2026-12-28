class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;

        for(int i = 0; i < grid.length; i ++)
        {
            for(int j = 0; j < grid[0].length; j ++)
            {
                if(grid[i][j] == 1)
                {
                    int area = dfs(grid,j,i);
                    max = Math.max(area, max);
                }
            }
        }

        return max;
    }

    public int dfs(int[][] grid,int x ,int y)
    {
        if(x < 0 || y < 0 || x >= grid[0].length || y >= grid.length || grid[y][x] != 1)
        {
            return 0;
        }

        int count = 1;
        grid[y][x] = 0;
        count += dfs(grid,x + 1, y);
        count += dfs(grid,x - 1, y);
        count += dfs(grid,x, y + 1);
        count += dfs(grid,x, y - 1);

        return count;
    }
}
