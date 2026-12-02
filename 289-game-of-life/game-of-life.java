class Solution {
    public void gameOfLife(int[][] board) {
        int m=board.length;
        int n=board[0].length;
        int[][] temp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int count=0;
                for(int x=-1;x<=1;x++){
                    for(int y=-1;y<=1;y++){
                        int r=i+x;
                        int c=j+y;
                        if(r>=0 && r<m && c>=0 && c<n){
                            if(x!=0 || y!=0){
                                count+=board[r][c];
                            }
                        }
                    }
                }
                if(board[i][j]==1){
                    if(count<2 || count>3)
                       temp[i][j]=0;
                    else
                       temp[i][j]=1;
                }else{
                    if(count==3)
                       temp[i][j]=1;
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                board[i][j]=temp[i][j];
            }
        }
    }
}