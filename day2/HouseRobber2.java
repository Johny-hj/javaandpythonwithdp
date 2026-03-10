package day2;

public class HouseRobber2 {

    static int Lirob(int[] nums, int start, int end){
        int p1 = 0;
        int p2 = 0;

        for(int i = start; i <= end; i++){
            int t = Math.max(p1, p2 + nums[i]);
            p2 = p1;
            p1 = t;
        }

        return p1;
    }

    static int Rob(int[] nums){
        int n = nums.length;

        if(n == 1) return nums[0];

        int case1 = Lirob(nums, 0, n-2);
        int case2 = Lirob(nums, 1, n-1);

        return Math.max(case1, case2);
    }

    public static void main(String[] args) {
        int[] nums = {2,3,2};

        int ans = Rob(nums);

        System.out.println(ans);
    }
}