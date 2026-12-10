class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap <Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        int i=0;
        while(i < operations.length){
            int ind=map.remove(operations[i][0]);
            nums[ind] =operations[i][1];
            map.put(operations[i][1],ind);
            i++;
        }
    return nums;
    }
}