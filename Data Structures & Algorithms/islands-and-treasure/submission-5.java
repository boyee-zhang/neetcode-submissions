class Solution {
    public static record node(int x, int y){};
    
    public static int INF = 2147483647;

    public void islandsAndTreasure(int[][] grid) {    
        Deque<node> q = new ArrayDeque<>();

        for(int i = 0; i < grid.length; i ++)
        {
            for(int j = 0; j < grid[0].length; j ++)
            {
                if(grid[i][j] == 0)
                {
                    q.add(new node(j,i));
                }
            }
        }

        // System.out.println(q);
        
        while(!q.isEmpty())
        {
            int size = q.size();

            System.out.println(size);

            for(int i = 0; i < size; i ++)
            {
                node n = q.poll();
                int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

                for(int[] dir : dirs)
                {
                    int nx = n.x + dir[0];
                    int ny = n.y + dir[1];

                    if(nx < 0 || ny < 0 || nx >= grid[0].length || ny >= grid.length || grid[ny][nx] != INF)
                    {
                        continue;
                    }

                    grid[ny][nx] = grid[n.y][n.x] + 1;
                    q.add(new node(nx,ny));
                }
            }
        }

        

    }
}
