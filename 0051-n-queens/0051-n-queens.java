class Solution {
    boolean isValid(int row, int col, List<String> board){
        int r = row, c = col;
        while(r >= 0){
            if(board.get(r).charAt(c) == 'Q') return false;
            r--;
        }
        r = row;
        while(r >= 0 && c >= 0){
            if(board.get(r).charAt(c) == 'Q') return false;
            r--;
            c--;
        }
        r = row;
         c = col;
        while(r >= 0 && c < board.size()){
            if(board.get(r).charAt(c) == 'Q') return false;
            r--;
            c++;
        }
        return true;
    }
    void func(List<String> board, List<List<String>> ans, int row){
        int n = board.size();
        if(row == n){
            ans.add(new ArrayList<>(board));
            return;
        }
        for(int col = 0; col < n; col++){
            if(isValid(row, col, board)){
                char[] temp = board.get(row).toCharArray();
                temp[col] = 'Q';
                board.set(row, new String(temp));
                func(board, ans, row + 1);
                temp[col] = '.';
                board.set(row, new String(temp));
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();

        List<String> board = new ArrayList<>();
        String str = "";
        for(int i = 0; i < n; i++){
            str += '.';
        }
        for(int i = 0; i < n; i++){
            board.add(str);
        }
        func(board, ans, 0);
        return ans;
    }
}