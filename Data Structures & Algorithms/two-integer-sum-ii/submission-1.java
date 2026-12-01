class Solution {
    public int[] twoSum(int[] nums, int target) {
        int l=0;
        int r= nums.length-1;
        while(true){
            int left = nums[l];
            int right = nums[r];

            if(left+right>target){r--;}
            else if(left+right<target){l++;}
            else return new int[]{++l,++r};


        }
        
    }
}
