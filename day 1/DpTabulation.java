public class DpTabulation {
    static int fibDt(int n){
        int[] fibDt=new int[8];
        fibDt[0]=0;
        fibDt[1]=1;
        for(int i=2;i<=n;i++){
            fibDt[i]=fibDt[i-1]+fibDt[i-2];
         }
         return fibDt[n];
    }
    

public static void main(String[] args){
    int ans=fibDt(5);
    System.out.println(ans);
}
}
