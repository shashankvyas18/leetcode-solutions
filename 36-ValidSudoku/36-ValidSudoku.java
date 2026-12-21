// Last updated: 21/12/2026, 14:12:07
class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        Set sudokuSet = new HashSet<>();

        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){

                    if(board[i][j]!='.'){
                        if(!sudokuSet.add("row"+i+board[i][j])
                        || !sudokuSet.add("col"+j+board[i][j])
                        || !sudokuSet.add("grid"+i/3+j/3+board[i][j])){
                            return false;
                        }
                    }
            }
        }
        return true;

    }
}