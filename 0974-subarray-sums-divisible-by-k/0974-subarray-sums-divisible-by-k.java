class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int c=0,sum=0;

        int[] seen = new int[k];
        seen[0] = 1;

       for(int n:nums){
        sum+=n;

        int rem =((sum %k)+k) %k;
        c+=seen[rem];
        seen[rem]++;
       } 
       
    return c;
    }
}