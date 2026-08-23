class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(Integer num:nums){
            set.add(num);
        }

        int result=0;
        for(int num:nums){
            if(!set.contains(num-1)){
                int streak = 1;
                int currentNum = num;

                while(set.contains(currentNum+1)){
                    streak+=1;
                    currentNum +=1;
                }

                result = Math.max(result,streak);

            }

            
        }

return result;


    }
}
