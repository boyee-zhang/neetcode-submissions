class Solution {
    public int orangesRotting(int[][] grid) {
        
        Deque<int[]> q = new ArrayDeque<>();

        for(int i = 0; i < grid.length; i ++)
        {
            for(int j = 0; j < grid[0].length; j ++)
            {
                if(grid[i][j] == 2)
                {
                    q.add(new int[] {j,i});
                }
            }
        }

        int count = 0;

        while(!q.isEmpty())
        {
            int size = q.size();

            for(int i = 0; i < size; i ++)
            {
                int[] node = q.poll();

                int[][] dirs = {{1,0},{-1,0},{0,-1},{0,1}};
                
                
                for(int[] dir : dirs)
                {
                    int nx = node[0] + dir[0];
                    int ny = node[1] + dir[1];

                    if(nx < 0 || ny < 0 || nx >= grid[0].length || ny >= grid.length || grid[ny][nx] != 1)
                    {
                        continue;
                    }

                    grid[ny][nx] = 0;
                    q.add(new int[] {nx,ny});
                }
            }

            count ++;
        }

        for(int i = 0; i < grid.length; i ++)
        {
            for(int j = 0; j < grid[0].length; j ++)
            {
                if(grid[i][j] == 1)
                {
                    return -1;
                }
            }
        }

        System.out.println(count);
        return count != 0 ? count - 1 : 0;
    }
}
