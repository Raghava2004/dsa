class Solution {
    public int maxArea(int[] heights) {

        if(heights == null){
            return 0;
        }

        int l=0;
        int r=heights.length-1;
        int vol = 0;
        int res = 0;
        while(l<r){
            int diff = r-l;
            int left = heights[l];
            int right = heights[r];

            res = Math.min(left,right)*diff;
            vol = Math.max(res,vol);    

            if(left<right){
                l++;
            } else{
                r--;
            }



        }

        return vol;
        
    }
}
