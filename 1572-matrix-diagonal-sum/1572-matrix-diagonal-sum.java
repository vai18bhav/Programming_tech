class Solution {
    public int diagonalSum(int[][] mat) {
        int n=mat.length;
         int pri=0;
         int sec=0;
         for(int i=0;i<mat.length;i++){
            pri+=mat[i][i];
         }
         for(int i=0;i<mat.length;i++){
            sec+=mat[i][n-i-1];
         }
         int total = pri + sec;
         if(n%2==1){
            total-=mat[n/2][n/2];
         }
         return total;
    }
}