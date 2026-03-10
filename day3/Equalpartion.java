package day3;

public class Equalpartion {

    static boolean Equalpartion(int[] nums){
        int n = nums.length;
        
        int sum = 0;
        for(int x : nums)
            sum += x;

        if(sum % 2 != 0)
            return false;

        int t = sum / 2;

        boolean[][] dp = new boolean[n+1][t+1];

        for(int i=0;i<=n;i++)
            dp[i][0] = true;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=t;j++){
                if(nums[i-1] <= j)
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i-1]];
                else
                    dp[i][j] = dp[i-1][j];
            }
        }

        return dp[n][t];
    }

    public static void main(String[] args) {

        int[] nums = {2,1,3};

        boolean ans = Equalpartion(nums);

        System.out.println(ans);
    }
}