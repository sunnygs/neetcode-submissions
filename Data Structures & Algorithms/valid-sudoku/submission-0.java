class Solution {
    public boolean isValidSudoku(char[][] board) {
      int n = board.length;
       //check for rows
       for(int row=0;row<n;row++){
         Set<Character> selected = new HashSet<>();
         for(int i=0;i<n;i++){
            if(board[row][i] == '.') continue;
            if(selected.contains(board[row][i])) return false;
            selected.add(board[row][i]);
         }
       } 
       for(int col =0;col<n;col++){
         Set<Character> selected = new HashSet<>();
         for(int i=0;i<n;i++){
            if(board[i][col] == '.') continue;
            if(selected.contains(board[i][col]))return false;
            selected.add(board[i][col]);
         }
       }
       
       for(int squares =0;squares<9;squares++){
         Set<Character> seen = new HashSet<>();
         for(int i=0;i<=2;i++)
            for(int j=0;j<=2;j++){
               int row = (squares/3)*3 + i;
               int col = (squares%3)*3 + j;
               if(board[row][col] == '.') continue;
               if(seen.contains(board[row][col] ))return false;
               seen.add(board[row][col]);
            }
       }

       return true;
    }
}
