class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> duplicates= new ArrayList<>();

        for(int i = 0;i < nums.length;i++){
            int val =Math.abs(nums[i]);
            int tar= val - 1;

            if(nums[tar] < 0){
                duplicates.add(val);
            } 
            else{
                nums[tar] = -nums[tar];
            }
        }

    return duplicates;
    }
}
