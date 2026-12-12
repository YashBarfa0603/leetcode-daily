class Solution {
    public long maxProduct(int[] nums) {
        long mx1 = 0;
        long mx2 = 0;

        for(int num: nums){

            long i = Math.abs((long) num);

            if(i > mx1){
                mx2 = mx1;
                mx1 = i;
            }else if(i > mx2){
                mx2 = i;
            }
        }
        return mx1 * mx2 * 100000;
    }
}