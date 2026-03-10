package day2;

public class FrogJump {
    static int frogJump(int[] steps){
        if(steps.length==1) return 0;
        if(steps.length==2) return Math.abs(steps[1]- steps[0]);
        int[] dp= new int[steps.length];
        dp[0]=0;
        dp[1]=Math.abs(steps[0] - steps[1]);
        for(int i=2; i<steps.length;i++){
            int j1=dp[i-1]+Math.abs(steps[i-1]-steps[i]);
            int j2=dp[i-2]+Math.abs(steps[i-2]-steps[i]);
            dp[i]=Math.min(j1,j2);
        }
        return dp[steps.length-1];
    }
    public static void main(String[] args) {
        int[] steps={5,1,6,9,7};
        int ans=frogJump(steps);
        System.out.println(ans);
    }
}
