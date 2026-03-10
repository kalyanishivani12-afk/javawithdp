public class Rough{
    public static int minFallingPathSum(int[][] matrix){
     int n=matrix.length;
     int[][] dp=new int[n][n];
     for(int i=0;i<n;i++)
        dp[0][i]=matrix[0][i];
    for(int i=1;i<n;i++){
        for(int j=0;j<n;j++){
            int up=dp[i-1][j];
            int upLeft=(j>0)?dp[i-1][j-1]:Integer.MAX_VALUE;
            int upRight=(j<n-1)?dp[i-1][j+1]:Integer.MAX_VALUE;
            dp[i][j]=matrix[i][j]+Math.min(up,Math.min(upLeft,upRight));
        }
    }
    int min=Integer.MAX_VALUE;
    for(int j=0;j<n;j++){
        min=Math.min(min,dp[n-1][j]);
    }
    return min;
    }
public static void main(String[] args){
    int[][] matrix={
        {2,1,3},
        {6,5,4},
        {7,8,9}
    };
    int result=minFallingPathSum(matrix);
    System.out.println(result);
}
}
