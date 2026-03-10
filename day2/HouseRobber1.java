package day2;
public class HouseRobber1 {
    static int rob(int[] nums){
        if(nums.length==1) return nums[0];
        int p1=0;
        int p2=0;
        for(int i=0;i<nums.length;i++){
            int t=Math.max(p1,p2+nums[i]);
            p2=p1;
            p1=t;
        }
        return p1;
    }
    public static void main(String[] args) {
        int[] nums={2,7,9,3,1};
        int ans=rob(nums);
        System.out.println(ans);

    }
}
