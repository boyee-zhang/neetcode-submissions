class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        //two steps 
        // 1. check every 3 x 3 sub-boxes of the grid must non duplicated.
        // 2. check the every col and every row have non duplicated.


        int OFFSET = 3;

        int n = board[0].length;
        int m = board.length;

        int col = 0;
        int row = 0;

        while(row < m)
        {
            while(col < n)
            {   
                HashSet<Character> seen = new HashSet<>();

                for(int i = row ;i < row + 3 && i < m; i ++)
                {
                    for(int j = col; j < col + 3 && j < n; j ++)
                    {
                        if(Character.isDigit(board[i][j]) && seen.contains(board[i][j]))
                        {
                            return false;
                        }
                        seen.add(board[i][j]);
                    }
                }

                col += OFFSET;
            }

            col = 0;
            row += OFFSET;
        }

    
        for(int i = 0; i < m; i ++)
        {
            HashSet<Character> seen = new HashSet<>();

            for(int j = 0; j < n; j ++)
            {
                if(Character.isDigit(board[i][j]) && seen.contains(board[i][j]))
                {
                    return false;
                }
                seen.add(board[i][j]);
            }
        }

        for(int j = 0; j < n; j ++)
        {
            HashSet<Character> seen = new HashSet<>();

            for(int i = 0; i < m; i ++)
            {
                if(Character.isDigit(board[i][j]) && seen.contains(board[i][j]))
                {
                    return false;
                }
                seen.add(board[i][j]);
            }
        }
        


        return true;
    }
}
